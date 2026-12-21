using UnityEngine;

public sealed class PuzzleBootstrap : MonoBehaviour
{
    private void Awake()
    {
        if (GetComponent<PuzzleGame>() == null)
        {
            gameObject.AddComponent<PuzzleGame>();
        }
    }
}
