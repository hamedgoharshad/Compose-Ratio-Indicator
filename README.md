# Compose Ratio Indicator

A pager indicator for Jetpack Compose whose segments grow by a constant ratio. The active segment stretches smoothly while the pager is dragged.

https://user-images.githubusercontent.com/46170511/183113112-22c58d0e-1776-481e-8207-838b967c1b7a.mp4

## Use

The component is in the `:ratio-indicator` module. It needs only Compose Foundation, so it works with any design system.

```kotlin
val pagerState = rememberPagerState { 4 }

HorizontalPager(pagerState) { page -> /* … */ }

RatioIndicator(
    pagerState,
    activeColor = MaterialTheme.colorScheme.primary,
    inactiveColor = MaterialTheme.colorScheme.surfaceVariant,
    ratio = 2f,
)
```

There is also a version without a pager, for example for a stepper:

```kotlin
RatioIndicator(pageCount = 4, position = { step.toFloat() }, activeColor = …, inactiveColor = …)
```

| Parameter | Default | |
|---|---|---|
| `ratio` | `2f` | width of a segment relative to the one before; `1f` makes them equal, below `1f` they shrink |
| `firstSegmentWidth` | `20.dp` | width of the first segment |
| `height` | `7.dp` | |
| `spacing` | `3.dp` | gap between segments |

## Behaviour

- Always has as many segments as the pager has pages.
- If it does not fit, all segments shrink together and keep their ratio.
- The position is read only while drawing, so dragging does not recompose anything.
- Supports right-to-left layouts and reports the current page to accessibility services.

## Develop

```bash
./gradlew :sample:installDebug   # demo app with a slider for the ratio
./gradlew test lint
```

The geometry lives in `RatioSegments`, which has no Compose types and is tested on its own.
