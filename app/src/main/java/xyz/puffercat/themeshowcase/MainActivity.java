package xyz.puffercat.themeshowcase;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    public boolean onOptionsItemSelected(MenuItem item) { switch(item.getItemId()) {
        case R.id.about:
            Intent intent = new Intent(this, About.class);
            startActivity(intent);
            return(true);
        case R.id.update:
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://apps.puffercat.xyz/details/ThemeShowcase"));
            startActivity(browserIntent);
            return(true);
        case R.id.changelog:
            Intent changelogIntent = new Intent(this, Changelog.class);
            startActivity(changelogIntent);
            return(true);
    }
        return(super.onOptionsItemSelected(item));
    }




    public void onClickMaterial3DayNight(View v)
    {
        Intent intent = new Intent(this, Material3DayNight.class);
        startActivity(intent);
    }

    public void onClickMaterial3DayNightDialog(View v)
    {
        Intent intent = new Intent(this, Material3DayNightDialog.class);
        startActivity(intent);
    }

    public void onClickMaterial3DayNightDialogAlert(View v)
    {
        Intent intent = new Intent(this, Material3DayNightDialogAlert.class);
        startActivity(intent);
    }

    public void onClickMaterial3DayNightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, Material3DayNightDialogMinWidth.class);
        startActivity(intent);
    }

    public void onClickMaterial3DayNightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, Material3DayNightDialogWhenLarge.class);
        startActivity(intent);
    }

    public void onClickMaterial3DayNightNoActionBar(View v)
    {
        Intent intent = new Intent(this, Material3DayNightNoActionBar.class);
        startActivity(intent);
    }

    public void onClickMaterial3Dark(View v)
    {
        Intent intent = new Intent(this, Material3Dark.class);
        startActivity(intent);
    }

    public void onClickMaterial3DarkDialog(View v)
    {
        Intent intent = new Intent(this, Material3DarkDialog.class);
        startActivity(intent);
    }

    public void onClickMaterial3DarkDialogAlert(View v)
    {
        Intent intent = new Intent(this, Material3DarkDialogAlert.class);
        startActivity(intent);
    }

    public void onClickMaterial3DarkDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, Material3DarkDialogMinWidth.class);
        startActivity(intent);
    }

    public void onClickMaterial3DarkDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, Material3DarkDialogWhenLarge.class);
        startActivity(intent);
    }

    public void onClickMaterial3DarkNoActionBar(View v)
    {
        Intent intent = new Intent(this, Material3DarkNoActionBar.class);
        startActivity(intent);
    }

    public void onClickMaterial3Light(View v)
    {
        Intent intent = new Intent(this, Material3Light.class);
        startActivity(intent);
    }

    public void onClickMaterial3LightDialog(View v)
    {
        Intent intent = new Intent(this, Material3LightDialog.class);
        startActivity(intent);
    }

    public void onClickMaterial3LightDialogAlert(View v)
    {
        Intent intent = new Intent(this, Material3LightDialogAlert.class);
        startActivity(intent);
    }

    public void onClickMaterial3LightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, Material3LightDialogMinWidth.class);
        startActivity(intent);
    }

    public void onClickMaterial3LightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, Material3LightDialogWhenLarge.class);
        startActivity(intent);
    }

    public void onClickMaterial3LightNoActionBar(View v)
    {
        Intent intent = new Intent(this, Material3LightNoActionBar.class);
        startActivity(intent);
    }

    public void onClickMaterial3DynamicColorsDayNight(View v)
    {
        Intent intent = new Intent(this, Material3DynamicColorsDayNight.class);
        startActivity(intent);
    }

    public void onClickMaterial3DynamicColorsDark(View v)
    {
        Intent intent = new Intent(this, Material3DynamicColorsDark.class);
        startActivity(intent);
    }

    public void onClickMaterial3DynamicColorsLight(View v)
    {
        Intent intent = new Intent(this, Material3DynamicColorsLight.class);
        startActivity(intent);
    }



    public void onClickMaterialComponents(View v)
    {
        Intent intent = new Intent(this, MaterialComponents.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNight(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNight.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDarkActionBarBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDarkActionBarBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialog(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialog.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogAlert(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogAlert.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogAlertBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogAlertBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogFixedSize(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogFixedSize.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogFixedSizeBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogFixedSizeBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogMinWidthBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogMinWidthBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightNoActionBar(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightNoActionBar.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDayNightNoActionBarBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDayNightNoActionBarBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialog(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialog.class);
        startActivity(intent);
    }

    public void onClickMaterialComponentsDialogAlert(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogAlert.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogAlertBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogAlertBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogFixedSize(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogFixedSize.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogFixedSizeBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogFixedSizeBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogMinWidthBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogMinWidthBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsNoActionBar(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsNoActionBar.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsNoActionBarBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsDialogNoActionBarBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLight(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLight.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDarkActionBarBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDarkActionBarBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialog(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialog.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogAlert(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogAlert.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogAlertBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogAlertBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogFixedSize(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogFixedSize.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogFixedSizeBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogFixedSizeBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogMinWidthBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogMinWidthBridge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightNoActionBar(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightNoActionBar.class);
        startActivity(intent);
    }
    public void onClickMaterialComponentsLightNoActionBarBridge(View v)
    {
        Intent intent = new Intent(this, MaterialComponentsLightNoActionBarBridge.class);
        startActivity(intent);
    }
    public void onClickAppCompat(View v)
    {
        Intent intent = new Intent(this, AppCompat.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNight(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNight.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNightDialog(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNightDialog.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNightDialogAlert(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNightDialogAlert.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNightDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickAppCompatDayNightNoActionBar(View v)
    {
        Intent intent = new Intent(this, AppCompatDayNightNoActionBar.class);
        startActivity(intent);
    }
    public void onClickAppCompatDialog(View v)
    {
        Intent intent = new Intent(this, AppCompatDialog.class);
        startActivity(intent);
    }
    public void onClickAppCompatDialogAlert(View v)
    {
        Intent intent = new Intent(this, AppCompatDialogAlert.class);
        startActivity(intent);
    }
    public void onClickAppCompatDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, AppCompatDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickAppCompatDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, AppCompatDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickAppCompatNoActionBar(View v)
    {
        Intent intent = new Intent(this, AppCompatNoActionBar.class);
        startActivity(intent);
    }
    public void onClickAppCompatLight(View v)
    {
        Intent intent = new Intent(this, AppCompatLight.class);
        startActivity(intent);
    }
    public void onClickAppCompatLightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, AppCompatLightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickAppCompatLightDialog(View v)
    {
        Intent intent = new Intent(this, AppCompatLightDialog.class);
        startActivity(intent);
    }
    public void onClickAppCompatLightDialogAlert(View v)
    {
        Intent intent = new Intent(this, AppCompatLightDialogAlert.class);
        startActivity(intent);
    }
    public void onClickAppCompatLightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, AppCompatLightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickAppCompatLightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, AppCompatLightDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickAppCompatLightNoActionBar(View v)
    {
        Intent intent = new Intent(this, AppCompatLightNoActionBar.class);
        startActivity(intent);
    }
    public void onClickDesign(View v)
    {
        Intent intent = new Intent(this, Design.class);
        startActivity(intent);
    }
    public void onClickDesignNoActionBar(View v)
    {
        Intent intent = new Intent(this, DesignNoActionBar.class);
        startActivity(intent);
    }
    public void onClickDesignLight(View v)
    {
        Intent intent = new Intent(this, DesignLight.class);
        startActivity(intent);
    }
    public void onClickDesignLightNoActionBar(View v)
    {
        Intent intent = new Intent(this, DesignLightNoActionBar.class);
        startActivity(intent);
    }











    public void onClickActivityTheme(View v)
    {
        Intent intent = new Intent(this, Theme.class);
        startActivity(intent);
    }
    public void onClickActivityThemeBlack(View v)
    {
        Intent intent = new Intent(this, ThemeBlack.class);
        startActivity(intent);
    }public void onClickActivityThemeBlackNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeBlackNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeBlackNoTitleBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeBlackNoTitleBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefault(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefault.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultDayNight(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDayNight.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultDialog(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDialog.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultDialogAlert(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDialogAlert.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDialogMinWidth.class);
        startActivity(intent);
    }public void onClickActivityThemeDeviceDefaultDialogNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDialogNoActionBar.class);
        startActivity(intent);
    }public void onClickActivityThemeDeviceDefaultDialogNoActionBarMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDialogNoActionBarMinWidth.class);
        startActivity(intent);
    }
public void onClickActivityThemeDeviceDefaultDialogWhenLarge(View v)
{
    Intent intent = new Intent(this, ThemeDeviceDefaultDialogWhenLarge.class);
    startActivity(intent);
}
    public void onClickActivityThemeDeviceDefaultDialogWhenLargeNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultDialogWhenLargeNoActionBar.class);
        startActivity(intent);
    }

    public void onClickActivityThemeDeviceDefaultInputMethod(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultInputMethod.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultLight(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultLight.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultLightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultLightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultLightDialog(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultLightDialog.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultLightDialogAlert(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultLightDialogAlert.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultLightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultLightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeDeviceDefaultLightDialogNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeDeviceDefaultLightDialogNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloDialog(View v)
    {
        Intent intent = new Intent(this, ThemeHoloDialog.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeHoloDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloDialogNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloDialogNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloDialogNoActionBarMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeHoloDialogNoActionBarMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloDialogWhenLargeNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloDialogWhenLargeNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, ThemeHoloDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDialog(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDialog.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDialogNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDialogNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDialogNoActionBarMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDialogNoActionBarMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDialogWhenLargeNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDialogWhenLargeNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLight(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLight.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloInputMethod(View v)
    {
        Intent intent = new Intent(this, ThemeHoloInputMethod.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloNoActionBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeHoloNoActionBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloNoActionBarOverscan(View v)
    {
        Intent intent = new Intent(this, ThemeHoloNoActionBarOverscan.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloNoActionBarTranslucentDecor(View v)
    {
        Intent intent = new Intent(this, ThemeHoloNoActionBarTranslucentDecor.class);
        startActivity(intent);
    }

    public void onClickActivityThemeHoloPanel(View v)
    {
        Intent intent = new Intent(this, ThemeHoloPanel.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloWallpaper(View v)
    {
        Intent intent = new Intent(this, ThemeHoloWallpaper.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloWallpaperNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloWallpaperNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightPanel(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightPanel.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightNoActionBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightNoActionBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightNoActionBarOverscan(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightNoActionBarOverscan.class);
        startActivity(intent);
    }
    public void onClickActivityThemeHoloLightNoActionBarTranslucentDecor(View v)
    {
        Intent intent = new Intent(this, ThemeHoloLightNoActionBarTranslucentDecor.class);
        startActivity(intent);
    }
    public void onClickActivityThemeInputMethod(View v)
    {
        Intent intent = new Intent(this, ThemeInputMethod.class);
        startActivity(intent);
    }
    public void onClickActivityThemeLight(View v)
    {
        Intent intent = new Intent(this, ThemeLight.class);
        startActivity(intent);
    }
    public void onClickActivityThemeLightNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeLightNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeLightNoTitleBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeLightNoTitleBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeLightPanel(View v)
    {
        Intent intent = new Intent(this, ThemeLightPanel.class);
        startActivity(intent);
    }
    public void onClickActivityThemeLightWallpaperSettings(View v)
    {
        Intent intent = new Intent(this, ThemeLightWallpaperSettings.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterial(View v)
    {
        Intent intent = new Intent(this, ThemeMaterial.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialog(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialog.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogAlert(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogAlert.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogNoActionBarMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogNoActionBarMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogPresentation(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogPresentation.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialDialogWhenLargeNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialDialogWhenLargeNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialInputMethod(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialInputMethod.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLight(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLight.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDarkActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialog(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialog.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogAlert(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogAlert.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogNoActionBarMinWidth(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogNoActionBarMinWidth.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogPresentation(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogPresentation.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogWhenLarge(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogWhenLarge.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogWhenLargeDarkActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogWhenLargeDarkActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightDialogWhenLargeNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightDialogWhenLargeNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightLightStatusBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightLightStatusBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightNoActionBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightNoActionBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightNoActionBarOverscan(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightNoActionBarOverscan.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightNoActionBarTranslucentDecor(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightNoActionBarTranslucentDecor.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightPanel(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightPanel.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialLightVoice(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialLightVoice.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialNoActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialNoActionBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialNoActionBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialNoActionBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialNoActionBarTranslucentDecor(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialNoActionBarTranslucentDecor.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialPanel(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialPanel.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialSettings(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialSettings.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialVoice(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialVoice.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialWallpaper(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialWallpaper.class);
        startActivity(intent);
    }
    public void onClickActivityThemeMaterialWallpaperNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeMaterialWallpaperNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeNoDisplay(View v)
    {
        Intent intent = new Intent(this, ThemeNoDisplay.class);
        startActivity(intent);
    }
    public void onClickActivityThemeNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeNoTitleBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeNoTitleBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeNoTitleBarOverlayActionModes(View v)
    {
        Intent intent = new Intent(this, ThemeNoTitleBarOverlayActionModes.class);
        startActivity(intent);
    }
    public void onClickActivityThemePanel(View v)
    {
        Intent intent = new Intent(this, ThemePanel.class);
        startActivity(intent);
    }
    public void onClickActivityThemeTranslucent(View v)
    {
        Intent intent = new Intent(this, ThemeTranslucent.class);
        startActivity(intent);
    }
    public void onClickActivityThemeTranslucentNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeTranslucentNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeTranslucentNoTitleBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeTranslucentNoTitleBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeWallpaper(View v)
    {
        Intent intent = new Intent(this, ThemeWallpaper.class);
        startActivity(intent);
    }
    public void onClickActivityThemeWallpaperNoTitleBar(View v)
    {
        Intent intent = new Intent(this, ThemeWallpaperNoTitleBar.class);
        startActivity(intent);
    }
    public void onClickActivityThemeWallpaperNoTitleBarFullscreen(View v)
    {
        Intent intent = new Intent(this, ThemeWallpaperNoTitleBarFullscreen.class);
        startActivity(intent);
    }
    public void onClickActivityThemeWallpaperSettings(View v)
    {
        Intent intent = new Intent(this, ThemeWallpaperSettings.class);
        startActivity(intent);
    }
    public void onClickActivityThemeWithActionBar(View v)
    {
        Intent intent = new Intent(this, ThemeWithActionBar.class);
        startActivity(intent);
    }







    public void onClickActivityThemeHolo(View v)
    {
        Intent intent = new Intent(this, Holo.class);
        startActivity(intent);
    }

}
