# Solarized Theme Plugin

[![Build Status](https://ci.jenkins.io/job/Plugins/job/solarized-theme-plugin/job/master/badge/icon)](https://ci.jenkins.io/job/Plugins/job/solarized-theme-plugin/job/master/)
[![Gitter](https://badges.gitter.im/jenkinsci/ux-sig.svg)](https://gitter.im/jenkinsci/ux-sig?utm_source=badge&utm_medium=badge&utm_campaign=pr-badge)
[![Jenkins Plugin](https://img.shields.io/jenkins/plugin/v/solarized-theme.svg)](https://plugins.jenkins.io/solarized-theme)
[![Jenkins Plugin Installs](https://img.shields.io/jenkins/plugin/i/solarized-theme.svg?color=blue)](https://plugins.jenkins.io/solarized-theme)

![preview.png](preview.png)

## Introduction

This plugin provides Solarized (Light and Dark) themes for Jenkins.

Learn more about the Solarized color scheme on [Ethan Schoonover's website](https://ethanschoonover.com/solarized).

## Usage

After installing this plugin, go to _Manage Jenkins » Appearance » Theme_ and select the Solarized themes for light and/or dark mode:

* Solarized Light
* Solarized Dark

Existing instance settings using Solarized (System) migrate to Solarized Light and Solarized Dark.
The legacy JCasC value `theme: "solarizedSystem"` loads as Solarized Dark for both modes; use the following to follow the system setting:

```yaml
appearance:
  themeManager:
    theme:
      light: "solarizedLight"
      dark: "solarizedDark"
```

## Contributing

Refer to our [contribution guidelines](https://github.com/jenkinsci/.github/blob/master/CONTRIBUTING.md).

## LICENSE

Licensed under MIT, see [LICENSE](LICENSE.md).
