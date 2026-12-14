package io.jenkins.plugins.solarizedtheme;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.sameInstance;

import hudson.ExtensionList;
import hudson.diagnosis.OldDataMonitor;
import io.jenkins.plugins.thememanager.ThemeManagerPageDecorator;
import io.jenkins.plugins.thememanager.ThemeSelection;
import io.jenkins.plugins.thememanager.ThemeUserProperty;
import java.nio.file.Files;
import jenkins.model.Jenkins;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;
import org.jvnet.hudson.test.recipes.LocalData;

@WithJenkins
class SolarizedSystemThemeTest {

    @Test
    @LocalData
    void migratesInstanceSetting(JenkinsRule j) throws Exception {
        ThemeManagerPageDecorator decorator = ThemeManagerPageDecorator.get();
        ThemeSelection theme = decorator.getTheme();
        assertThat(theme.getLight(), instanceOf(SolarizedLightTheme.class));
        assertThat(theme.getDark(), instanceOf(SolarizedDarkTheme.class));
        assertThat(theme.getDark(), not(instanceOf(SolarizedSystemTheme.class)));
        assertThat(decorator.isDisableUserThemes(), is(true));
        String saved = Files.readString(j.jenkins
                .getRootDir()
                .toPath()
                .resolve("io.jenkins.plugins.thememanager.ThemeManagerPageDecorator.xml"));
        assertThat(saved, not(containsString("SolarizedSystemTheme")));
        assertThat(ExtensionList.lookupSingleton(OldDataMonitor.class).getData().isEmpty(), is(true));
    }

    @Test
    void preservesOtherSelections(JenkinsRule j) {
        ThemeManagerPageDecorator decorator = ThemeManagerPageDecorator.get();
        SolarizedDarkTheme dark = new SolarizedDarkTheme();
        decorator.setTheme(new ThemeSelection(new SolarizedSystemTheme(), dark));
        SolarizedSystemTheme.migrate();
        assertThat(decorator.getTheme().getLight(), instanceOf(SolarizedLightTheme.class));
        assertThat(decorator.getTheme().getDark(), sameInstance(dark));
        SolarizedLightTheme light = new SolarizedLightTheme();
        decorator.setTheme(new ThemeSelection(light, new SolarizedSystemTheme()));
        SolarizedSystemTheme.migrate();
        assertThat(decorator.getTheme().getLight(), sameInstance(light));
        assertThat(decorator.getTheme().getDark(), instanceOf(SolarizedDarkTheme.class));
        assertThat(decorator.getTheme().getDark(), not(instanceOf(SolarizedSystemTheme.class)));
    }

    @Test
    void userSettingStillLoads(JenkinsRule j) {
        ThemeUserProperty property =
                (ThemeUserProperty) Jenkins.XSTREAM2.fromXML("<io.jenkins.plugins.thememanager.ThemeUserProperty>"
                        + "<theme class=\"io.jenkins.plugins.solarizedtheme.SolarizedSystemTheme\"/>"
                        + "</io.jenkins.plugins.thememanager.ThemeUserProperty>");
        ThemeSelection theme = property.getTheme();
        SolarizedDarkTheme.DescriptorImpl dark = ExtensionList.lookupSingleton(SolarizedDarkTheme.DescriptorImpl.class);
        assertThat(theme.getLight().getDescriptor(), sameInstance(dark));
        assertThat(theme.getDark().getDescriptor(), sameInstance(dark));
    }

    @Test
    void rendersAsDark(JenkinsRule j) throws Exception {
        ThemeManagerPageDecorator.get().setTheme(ThemeSelection.of(new SolarizedSystemTheme()));
        try (JenkinsRule.WebClient wc = j.createWebClient()) {
            wc.getOptions().setJavaScriptEnabled(false);
            HtmlPage page = wc.goTo("");
            String json = page.getElementById("theme-manager-theme").getTextContent();
            assertThat(json, containsString("\"light\":\"solarized-dark\""));
            assertThat(json, containsString("\"dark\":\"solarized-dark\""));
            assertThat(page.getWebResponse().getContentAsString(), containsString("solarized-dark.css"));
        }
    }

    @Test
    void savingAppearanceReplacesIt(JenkinsRule j) throws Exception {
        ThemeManagerPageDecorator.get().setTheme(ThemeSelection.of(new SolarizedSystemTheme()));
        try (JenkinsRule.WebClient wc = j.createWebClient()) {
            j.submit(wc.goTo("manage/appearance/").getFormByName("config"));
        }
        ThemeSelection theme = ThemeManagerPageDecorator.get().getTheme();
        assertThat(theme.getLight(), instanceOf(SolarizedDarkTheme.class));
        assertThat(theme.getLight(), not(instanceOf(SolarizedSystemTheme.class)));
        assertThat(theme.getDark(), not(instanceOf(SolarizedSystemTheme.class)));
    }
}
