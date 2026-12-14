package io.jenkins.plugins.solarizedtheme;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import org.jenkinsci.Symbol;
import org.kohsuke.stapler.DataBoundConstructor;

public class SolarizedDarkTheme extends AbstractSolarizedTheme {

    public static final String CSS = "solarized-dark.css";

    @DataBoundConstructor
    public SolarizedDarkTheme() {
        // Stapler
    }

    @Extension
    // The old system symbol remains loadable as Solarized Dark.
    @Symbol({"solarizedDark", "solarizedSystem"})
    public static class DescriptorImpl extends AbstractSolarizedThemeDescriptor {

        @Override
        public String getThemeKey() {
            return "solarized-dark";
        }

        @Override
        public ThemeManagerFactory getInstance() {
            return new SolarizedDarkTheme();
        }

        @Override
        public String getThemeCssSuffix() {
            return CSS;
        }

        @NonNull
        @Override
        public String getDisplayName() {
            return "Solarized Dark";
        }
    }
}
