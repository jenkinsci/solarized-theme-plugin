package io.jenkins.plugins.solarizedtheme;

import hudson.ExtensionList;
import hudson.init.InitMilestone;
import hudson.init.Initializer;
import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import io.jenkins.plugins.thememanager.ThemeManagerFactoryDescriptor;
import io.jenkins.plugins.thememanager.ThemeManagerPageDecorator;
import io.jenkins.plugins.thememanager.ThemeSelection;
import java.util.logging.Logger;
import org.kohsuke.accmod.Restricted;
import org.kohsuke.accmod.restrictions.NoExternalUse;

/**
 * Legacy Solarized (System) settings render as Solarized Dark until replaced.
 *
 * @deprecated select {@link SolarizedLightTheme} for light mode and {@link SolarizedDarkTheme} for dark mode
 */
@Deprecated
@Restricted(NoExternalUse.class)
public class SolarizedSystemTheme extends SolarizedDarkTheme {

    private static final Logger LOGGER = Logger.getLogger(SolarizedSystemTheme.class.getName());

    @Override
    public ThemeManagerFactoryDescriptor getDescriptor() {
        return ExtensionList.lookupSingleton(SolarizedDarkTheme.DescriptorImpl.class);
    }

    @Initializer(after = InitMilestone.SYSTEM_CONFIG_ADAPTED)
    public static void migrate() {
        ThemeManagerPageDecorator decorator = ThemeManagerPageDecorator.get();
        ThemeSelection selection = decorator.getTheme();
        ThemeManagerFactory light = selection.getLight();
        ThemeManagerFactory dark = selection.getDark();
        if (!(light instanceof SolarizedSystemTheme) && !(dark instanceof SolarizedSystemTheme)) {
            return;
        }
        decorator.setTheme(new ThemeSelection(
                light instanceof SolarizedSystemTheme ? new SolarizedLightTheme() : light,
                dark instanceof SolarizedSystemTheme ? new SolarizedDarkTheme() : dark));
        decorator.save();
        LOGGER.info("Replaced Solarized (System) with Solarized Light for light mode and Solarized Dark for dark mode");
    }
}
