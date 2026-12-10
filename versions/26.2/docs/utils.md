---
hide: [navigation]
---

# Various utilities

This page serves as a non-exhaustive list of utilities provided by talelib.

## `TaleUtils`

[`TaleUtils`](https://maven.xtale.net/javadoc/releases/net/xtale/talelib-common/latest/.cache/unpack/net/xtale/talelib/utils/TaleUtils.html) is a beautiful utility class with a bunch of functions that may or may not be of use to you. [`PlatformTaleUtils`](https://maven.xtale.net/javadoc/releases/net/xtale/talelib-common/latest/.cache/unpack/net/xtale/talelib/utils/PlatformTaleUtils.html) also provides a few methods that have differing implementations depending on the mod loader.

## `SilentButtonWidget`

[`SilentButtonWidget`](https://maven.xtale.net/javadoc/releases/net/xtale/talelib-common/latest/.cache/unpack/net/xtale/talelib/utils/SilentButtonWidget.html) is virtually identical to a button, but without the sound when it's clicked. Useful if you want to make a button that plays another sound.

## `PlayerArgumentType` :fabric:

[`PlayerArgumentType`](https://maven.xtale.net/javadoc/releases/net/xtale/talelib-fabric/latest/.cache/unpack/net/xtale/talelib/fabric/PlayerArgumentType.html) is a _client_ argument type that can be used to autocomplete to any player present in the current world, but also allows to take in an UUID. See [the Fabric documentation](https://docs.fabricmc.net/develop/commands/basics) for usage.
