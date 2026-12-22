using System;
using UnityEngine;
using UnityEngine.EventSystems;
using UnityEngine.UI;

public sealed class PuzzleGame : MonoBehaviour
{
    private const int GridSize = 4;
    private const int TileCount = GridSize * GridSize;

    private readonly int[] positions = new int[TileCount];
    private readonly TileController[] tiles = new TileController[TileCount];
    private Text movesText;
    private Text statusText;
    private GameObject winPanel;
    private int moves;

    private void Awake()
    {
        BuildInterface();
        NewGame();
    }

    private void BuildInterface()
    {
        var canvasObject = new GameObject("Canvas", typeof(Canvas), typeof(CanvasScaler), typeof(GraphicRaycaster));
        canvasObject.transform.SetParent(transform);
        var canvas = canvasObject.GetComponent<Canvas>();
        canvas.renderMode = RenderMode.ScreenSpaceOverlay;
        var scaler = canvasObject.GetComponent<CanvasScaler>();
        scaler.uiScaleMode = CanvasScaler.ScaleMode.ScaleWithScreenSize;
        scaler.referenceResolution = new Vector2(1080, 1920);
        scaler.matchWidthOrHeight = 0.5f;

        var eventSystem = new GameObject("EventSystem", typeof(EventSystem), typeof(StandaloneInputModule));
        eventSystem.transform.SetParent(transform);

        var background = CreateImage("Background", canvasObject.transform, new Color(0.055f, 0.075f, 0.065f));
        Stretch(background.rectTransform);

        var panel = CreateImage("GamePanel", canvasObject.transform, new Color(0.10f, 0.14f, 0.12f));
        SetRect(panel.rectTransform, Vector2.zero, Vector2.zero, new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(940, 1440));

        var title = CreateText("Title", panel.transform, "SLIDE PUZZLE", 68, FontStyle.Bold, new Color(0.94f, 0.88f, 0.73f));
        SetRect(title.rectTransform, new Vector2(0, 610), new Vector2(0, 610), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(800, 90));

        statusText = CreateText("Status", panel.transform, "Arrange the tiles in order", 34, FontStyle.Normal, new Color(0.65f, 0.77f, 0.68f));
        SetRect(statusText.rectTransform, new Vector2(0, 515), new Vector2(0, 515), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(800, 65));

        movesText = CreateText("Moves", panel.transform, "Moves: 0", 42, FontStyle.Bold, Color.white);
        SetRect(movesText.rectTransform, new Vector2(0, 430), new Vector2(0, 430), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(800, 70));

        var grid = CreateImage("Grid", panel.transform, new Color(0.055f, 0.075f, 0.065f));
        SetRect(grid.rectTransform, new Vector2(0, 20), new Vector2(0, 20), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(880, 880));
        var layout = grid.gameObject.AddComponent<GridLayoutGroup>();
        layout.constraint = GridLayoutGroup.Constraint.FixedColumnCount;
        layout.constraintCount = GridSize;
        layout.cellSize = new Vector2(200, 200);
        layout.spacing = new Vector2(18, 18);
        layout.padding = new RectOffset(20, 20, 20, 20);
        layout.childAlignment = TextAnchor.MiddleCenter;

        for (var i = 0; i < TileCount; i++)
        {
            var tile = CreateTile(grid.transform, i);
            tiles[i] = tile;
        }

        var restart = CreateButton("Restart", panel.transform, "NEW PUZZLE", 38);
        SetRect(restart.GetComponent<RectTransform>(), new Vector2(0, -550), new Vector2(0, -550), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(560, 110));
        restart.onClick.AddListener(NewGame);

        BuildWinPanel(canvasObject.transform);
    }

    private void BuildWinPanel(Transform parent)
    {
        winPanel = CreateImage("WinPanel", parent, new Color(0.035f, 0.045f, 0.04f, 0.94f)).gameObject;
        Stretch(winPanel.GetComponent<RectTransform>());

        var card = CreateImage("WinCard", winPanel.transform, new Color(0.12f, 0.17f, 0.14f));
        SetRect(card.rectTransform, Vector2.zero, Vector2.zero, new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(800, 760));

        var complete = CreateText("Complete", card.transform, "PUZZLE COMPLETE!", 62, FontStyle.Bold, new Color(0.94f, 0.88f, 0.73f));
        SetRect(complete.rectTransform, new Vector2(0, 190), new Vector2(0, 190), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(700, 130));

        var summary = CreateText("Summary", card.transform, "", 38, FontStyle.Normal, Color.white);
        SetRect(summary.rectTransform, new Vector2(0, 35), new Vector2(0, 35), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(700, 110));
        summary.name = "WinSummary";

        var again = CreateButton("PlayAgain", card.transform, "PLAY AGAIN", 38);
        SetRect(again.GetComponent<RectTransform>(), new Vector2(0, -180), new Vector2(0, -180), new Vector2(0.5f, 0.5f), new Vector2(0.5f, 0.5f), new Vector2(520, 110));
        again.onClick.AddListener(NewGame);
        winPanel.SetActive(false);
    }

    private TileController CreateTile(Transform parent, int index)
    {
        var button = CreateButton("Tile" + index, parent, "", 58);
        var controller = button.gameObject.AddComponent<TileController>();
        controller.Initialize(this, button);
        return controller;
    }

    private void NewGame()
    {
        moves = 0;
        movesText.text = "Moves: 0";
        statusText.text = "Arrange the tiles in order";
        winPanel.SetActive(false);

        for (var i = 0; i < TileCount; i++)
        {
            positions[i] = i < TileCount - 1 ? i : -1;
        }

        Shuffle();
        UpdateTiles();
    }

    private void Shuffle()
    {
        for (var turn = 0; turn < 180; turn++)
        {
            var blank = Array.IndexOf(positions, -1);
            var neighbors = GetNeighbors(blank);
            var chosen = neighbors[UnityEngine.Random.Range(0, neighbors.Count)];
            Swap(blank, chosen);
        }

        if (IsSolved())
        {
            Swap(Array.IndexOf(positions, -1), GetNeighbors(Array.IndexOf(positions, -1))[0]);
        }
    }

    private System.Collections.Generic.List<int> GetNeighbors(int index)
    {
        var result = new System.Collections.Generic.List<int>();
        var row = index / GridSize;
        var column = index % GridSize;
        if (row > 0) result.Add(index - GridSize);
        if (row < GridSize - 1) result.Add(index + GridSize);
        if (column > 0) result.Add(index - 1);
        if (column < GridSize - 1) result.Add(index + 1);
        return result;
    }

    private void Swap(int first, int second)
    {
        (positions[first], positions[second]) = (positions[second], positions[first]);
    }

    public void TryMove(int number)
    {
        var tileIndex = Array.IndexOf(positions, number);
        var blankIndex = Array.IndexOf(positions, -1);
        if (!GetNeighbors(blankIndex).Contains(tileIndex))
        {
            return;
        }

        Swap(tileIndex, blankIndex);
        moves++;
        movesText.text = "Moves: " + moves;
        UpdateTiles();

        if (IsSolved())
        {
            statusText.text = "Perfect!";
            winPanel.SetActive(true);
            var summary = winPanel.transform.Find("WinCard/WinSummary").GetComponent<Text>();
            summary.text = "Solved in " + moves + " moves";
        }
    }

    private bool IsSolved()
    {
        for (var i = 0; i < TileCount - 1; i++)
        {
            if (positions[i] != i)
            {
                return false;
            }
        }
        return positions[TileCount - 1] == -1;
    }

    private void UpdateTiles()
    {
        for (var i = 0; i < TileCount; i++)
        {
            tiles[i].SetNumber(positions[i]);
        }
    }

    private static Image CreateImage(string name, Transform parent, Color color)
    {
        var gameObject = new GameObject(name, typeof(RectTransform), typeof(CanvasRenderer), typeof(Image));
        gameObject.transform.SetParent(parent, false);
        var image = gameObject.GetComponent<Image>();
        image.color = color;
        return image;
    }

    private static Text CreateText(string name, Transform parent, string value, int fontSize, FontStyle style, Color color)
    {
        var gameObject = new GameObject(name, typeof(RectTransform), typeof(CanvasRenderer), typeof(Text));
        gameObject.transform.SetParent(parent, false);
        var text = gameObject.GetComponent<Text>();
        text.text = value;
        text.font = Resources.GetBuiltinResource<Font>("LegacyRuntime.ttf");
        text.fontSize = fontSize;
        text.fontStyle = style;
        text.color = color;
        text.alignment = TextAnchor.MiddleCenter;
        text.raycastTarget = false;
        return text;
    }

    private static Button CreateButton(string name, Transform parent, string value, int fontSize)
    {
        var gameObject = new GameObject(name, typeof(RectTransform), typeof(CanvasRenderer), typeof(Image), typeof(Button));
        gameObject.transform.SetParent(parent, false);
        var image = gameObject.GetComponent<Image>();
        image.color = new Color(0.77f, 0.49f, 0.28f);
        var button = gameObject.GetComponent<Button>();
        var label = CreateText("Label", gameObject.transform, value, fontSize, FontStyle.Bold, Color.white);
        Stretch(label.rectTransform);
        return button;
    }

    private static void SetRect(RectTransform rect, Vector2 anchoredPosition, Vector2 position, Vector2 anchorMin, Vector2 anchorMax, Vector2 size)
    {
        rect.anchorMin = anchorMin;
        rect.anchorMax = anchorMax;
        rect.anchoredPosition = anchoredPosition;
        rect.sizeDelta = size;
    }

    private static void Stretch(RectTransform rect)
    {
        rect.anchorMin = Vector2.zero;
        rect.anchorMax = Vector2.one;
        rect.offsetMin = Vector2.zero;
        rect.offsetMax = Vector2.zero;
    }
}

public sealed class TileController : MonoBehaviour
{
    private PuzzleGame game;
    private Button button;
    private Text label;
    private int number;

    public void Initialize(PuzzleGame puzzleGame, Button puzzleButton)
    {
        game = puzzleGame;
        button = puzzleButton;
        label = puzzleButton.transform.Find("Label").GetComponent<Text>();
        button.onClick.AddListener(OnClick);
    }

    public void SetNumber(int value)
    {
        number = value;
        if (value < 0)
        {
            label.text = "";
            button.image.color = new Color(0.055f, 0.075f, 0.065f);
            button.interactable = false;
            return;
        }

        label.text = (value + 1).ToString();
        button.image.color = new Color(0.77f, 0.49f, 0.28f);
        button.interactable = true;
    }

    private void OnClick()
    {
        game.TryMove(number);
    }
}
