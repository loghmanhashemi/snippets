using System;
using System.IO;
using UnityEditor;
using UnityEditor.Android;
using UnityEditor.Build.Reporting;
using UnityEngine;

public static class AndroidBuild
{
    [MenuItem("Simple Puzzle/Build Android APK")]
    public static void BuildApk()
    {
        ConfigureAndroidToolchain();
        PlayerSettings.productName = "Simple 2D Puzzle";
        PlayerSettings.bundleVersion = "1.0";
        PlayerSettings.SetApplicationIdentifier(BuildTargetGroup.Android, "com.simpleshop.puzzle");
        PlayerSettings.Android.bundleVersionCode = 1;
        PlayerSettings.Android.minSdkVersion = AndroidSdkVersions.AndroidApiLevel24;
        PlayerSettings.Android.targetSdkVersion = AndroidSdkVersions.AndroidApiLevel35;
        PlayerSettings.defaultInterfaceOrientation = UIOrientation.Portrait;
        PlayerSettings.allowedAutorotateToPortrait = true;
        PlayerSettings.allowedAutorotateToPortraitUpsideDown = false;
        PlayerSettings.allowedAutorotateToLandscapeRight = false;
        PlayerSettings.allowedAutorotateToLandscapeLeft = false;
        PlayerSettings.SetScriptingBackend(BuildTargetGroup.Android, ScriptingImplementation.Mono2x);
        EditorUserBuildSettings.androidBuildSystem = AndroidBuildSystem.Gradle;
        EditorUserBuildSettings.buildAppBundle = false;

        EditorUserBuildSettings.SwitchActiveBuildTarget(BuildTargetGroup.Android, BuildTarget.Android);
        EditorBuildSettings.scenes = new[]
        {
            new EditorBuildSettingsScene("Assets/Scenes/Main.unity", true),
        };

        var outputDirectory = Path.Combine(Directory.GetCurrentDirectory(), "Builds", "Android");
        Directory.CreateDirectory(outputDirectory);
        var outputPath = Path.Combine(outputDirectory, "Simple2DPuzzle.apk");

        var report = BuildPipeline.BuildPlayer(
            new[] { "Assets/Scenes/Main.unity" },
            outputPath,
            BuildTarget.Android,
            BuildOptions.None);

        if (report.summary.result != BuildResult.Succeeded)
        {
            throw new Exception("Android APK build failed: " + report.summary.result);
        }

        Debug.Log("Android APK created at " + outputPath);
    }

    public sealed class AndroidGradleRepositoryPatch : IPostGenerateGradleAndroidProject
    {
        public int callbackOrder => 0;

        public void OnPostGenerateGradleAndroidProject(string path)
        {
            var root = Directory.GetParent(path).FullName;
            var settingsPath = Path.Combine(root, "settings.gradle");
            var settings = File.ReadAllText(settingsPath);
            const string marker = "dependencyResolutionManagement {\n    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)\n    repositories {\n";
            const string replacement =
                "dependencyResolutionManagement {\n    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)\n    repositories {\n        maven { url 'https://maven.aliyun.com/repository/google' }\n";

            if (!settings.Contains(replacement))
            {
                settings = settings.Replace(marker, replacement);
                File.WriteAllText(settingsPath, settings);
            }

            PatchSdkLevel(Path.Combine(root, "launcher", "build.gradle"));
            PatchSdkLevel(Path.Combine(root, "unityLibrary", "build.gradle"));
        }

        private static void PatchSdkLevel(string buildPath)
        {
            var build = File.ReadAllText(buildPath);
            build = build.Replace("compileSdkVersion 37", "compileSdkVersion 35");
            build = build.Replace("targetSdkVersion 37", "targetSdkVersion 35");
            File.WriteAllText(buildPath, build);
        }
    }

    private static void ConfigureAndroidToolchain()
    {
        var sdkPath = Environment.GetEnvironmentVariable("ANDROID_SDK_ROOT");
        var ndkPath = Environment.GetEnvironmentVariable("ANDROID_NDK_ROOT");
        var jdkPath = Environment.GetEnvironmentVariable("JAVA_HOME");

        if (!string.IsNullOrEmpty(sdkPath))
        {
            EditorPrefs.SetString("AndroidSdkRoot", sdkPath);
        }
        if (!string.IsNullOrEmpty(ndkPath))
        {
            EditorPrefs.SetString("AndroidNdkRoot", ndkPath);
        }
        if (!string.IsNullOrEmpty(jdkPath))
        {
            EditorPrefs.SetString("JdkPath", jdkPath);
        }
    }
}
