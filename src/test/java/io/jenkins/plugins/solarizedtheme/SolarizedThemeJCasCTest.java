package io.jenkins.plugins.solarizedtheme;

import static io.jenkins.plugins.casc.misc.Util.toStringFromYamlFile;
import static io.jenkins.plugins.casc.misc.Util.toYamlString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;

import hudson.ExtensionList;
import io.jenkins.plugins.casc.ConfigurationContext;
import io.jenkins.plugins.casc.ConfiguratorRegistry;
import io.jenkins.plugins.casc.impl.configurators.GlobalConfigurationCategoryConfigurator;
import io.jenkins.plugins.casc.misc.ConfiguredWithCode;
import io.jenkins.plugins.casc.misc.JenkinsConfiguredWithCodeRule;
import io.jenkins.plugins.casc.misc.junit.jupiter.WithJenkinsConfiguredWithCode;
import io.jenkins.plugins.casc.model.Mapping;
import io.jenkins.plugins.thememanager.ThemeManagerPageDecorator;
import io.jenkins.plugins.thememanager.ThemeSelection;
import java.util.Objects;
import jenkins.appearance.AppearanceCategory;
import jenkins.model.GlobalConfigurationCategory;
import org.junit.jupiter.api.Test;

@WithJenkinsConfiguredWithCode
class SolarizedThemeJCasCTest {

    @Test
    @ConfiguredWithCode("ConfigurationAsCodeSystem.yml")
    void legacySystem(JenkinsConfiguredWithCodeRule j) throws Exception {
        assertTheme(SolarizedDarkTheme.class, SolarizedDarkTheme.class);
        assertExport("ConfigurationAsCodeExportSystem.yml");
    }

    @Test
    @ConfiguredWithCode("ConfigurationAsCodeLightAndDark.yml")
    void lightAndDark(JenkinsConfiguredWithCodeRule j) throws Exception {
        assertTheme(SolarizedLightTheme.class, SolarizedDarkTheme.class);
        assertExport("ConfigurationAsCodeExportLightAndDark.yml");
    }

    private static void assertTheme(Class<?> light, Class<?> dark) {
        ThemeManagerPageDecorator decorator = ThemeManagerPageDecorator.get();
        ThemeSelection theme = decorator.getTheme();
        assertThat(decorator.isDisableUserThemes(), is(true));
        assertThat(theme.getLight(), instanceOf(light));
        assertThat(theme.getDark(), instanceOf(dark));
    }

    private void assertExport(String expectedFile) throws Exception {
        ConfigurationContext context = new ConfigurationContext(ConfiguratorRegistry.get());
        GlobalConfigurationCategory category =
                ExtensionList.lookup(AppearanceCategory.class).get(0);
        GlobalConfigurationCategoryConfigurator configurator = new GlobalConfigurationCategoryConfigurator(category);
        Mapping root = Objects.requireNonNull(configurator.describe(configurator.getTargetComponent(context), context))
                .asMapping();
        assertThat(toYamlString(root.get("themeManager")), is(toStringFromYamlFile(this, expectedFile)));
    }
}
