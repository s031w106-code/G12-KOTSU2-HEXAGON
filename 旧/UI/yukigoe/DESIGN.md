---
name: Yukigoe
colors:
  surface: '#f9f9ff'
  surface-dim: '#d7d9e5'
  surface-bright: '#f9f9ff'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f1f3ff'
  surface-container: '#ebedf9'
  surface-container-high: '#e6e8f3'
  surface-container-highest: '#e0e2ed'
  on-surface: '#181c24'
  on-surface-variant: '#414755'
  inverse-surface: '#2d3039'
  inverse-on-surface: '#eef0fc'
  outline: '#727786'
  outline-variant: '#c1c6d7'
  surface-tint: '#005ac4'
  primary: '#0057bf'
  on-primary: '#ffffff'
  primary-container: '#006fef'
  on-primary-container: '#fefcff'
  inverse-primary: '#aec6ff'
  secondary: '#415d98'
  on-secondary: '#ffffff'
  secondary-container: '#a2beff'
  on-secondary-container: '#2e4c85'
  tertiary: '#9f3c00'
  on-tertiary: '#ffffff'
  tertiary-container: '#c84d00'
  on-tertiary-container: '#fffbff'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#d8e2ff'
  primary-fixed-dim: '#aec6ff'
  on-primary-fixed: '#001a42'
  on-primary-fixed-variant: '#004396'
  secondary-fixed: '#d8e2ff'
  secondary-fixed-dim: '#aec6ff'
  on-secondary-fixed: '#001a43'
  on-secondary-fixed-variant: '#27457e'
  tertiary-fixed: '#ffdbcd'
  tertiary-fixed-dim: '#ffb596'
  on-tertiary-fixed: '#360f00'
  on-tertiary-fixed-variant: '#7d2d00'
  background: '#f9f9ff'
  on-background: '#181c24'
  surface-variant: '#e0e2ed'
typography:
  display-lg:
    fontFamily: Hanken Grotesk
    fontSize: 48px
    fontWeight: '800'
    lineHeight: 56px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Hanken Grotesk
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
  headline-lg-mobile:
    fontFamily: Hanken Grotesk
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
  headline-md:
    fontFamily: Hanken Grotesk
    fontSize: 24px
    fontWeight: '600'
    lineHeight: 32px
  body-lg:
    fontFamily: Hanken Grotesk
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Hanken Grotesk
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-md:
    fontFamily: Hanken Grotesk
    fontSize: 14px
    fontWeight: '600'
    lineHeight: 20px
    letterSpacing: 0.05em
  code-sm:
    fontFamily: Hanken Grotesk
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.02em
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 8px
  xs: 4px
  sm: 12px
  md: 24px
  lg: 48px
  xl: 80px
  container-max: 1280px
  gutter: 24px
---

## Brand & Style

The brand personality is **Precise, Resilient, and Energetic**, evolving from a serene winter silence into a more active, high-visibility technical tool. It reflects the dual nature of Iwate’s winter: the steadfastness of regional infrastructure and the dynamic energy of active navigation. The system remains a bridge between citizens and their environment, now with an increased emphasis on clear, high-contrast action.

The visual style is **Modern Professional with Technical Accents**, utilizing structured layouts and functional geometry. The "Hexagon" motif remains a core structural element—representing ice crystals and stability—but it is balanced with a more "Rounded" aesthetic to ensure high utility and a contemporary feel.

**Visual Principles:**
- **Clarity over Decoration:** Information density is high but organized through a rigorous grid.
- **High-Contrast Utility:** Prioritizing visibility in varied lighting conditions through a bold, primary-driven palette.
- **Technical Trust:** Using clean, sans-serif detailing to suggest real-time data accuracy and modern reliability.

## Colors

The palette is inspired by high-visibility winter gear and technical instrumentation against a slate sky.

- **Primary (Vivid Blue - #0076FE):** A high-energy blue representing modern connectivity and active guidance. Used for core branding, primary buttons, and heavy headings.
- **Secondary (Steel Blue - #5A76B2):** A muted, structural tone used for supporting elements, secondary containers, and information grouping.
- **Tertiary (Safety Orange - #D55300):** A warm, high-contrast accent derived from warning markers. Reserved for critical alerts, pathfinding, and interactive data states.
- **Neutral (Slate - #747781):** A functional foundation that provides a balanced, low-glare surface for extended reading and UI stability.

System status colors (Red/Amber/Green) should maintain high saturation to maintain visibility against the vibrant primary palette.

## Typography

**Hanken Grotesk** is used across all levels to provide a unified, contemporary technical feel. 

- **Display & Headlines:** Use heavier weights (700-800) with slight negative letter spacing to create a dense, authoritative "block" feel.
- **Body Text:** Standardized at 16px for optimal legibility in outdoor, high-glare conditions.
- **Labels:** Always use uppercase or increased tracking for clear differentiation from body copy.
- **Regional Context:** When rendering Japanese text (e.g., "盛岡市" or "ゆきごえ"), pair with a high-quality Gothic typeface that matches the optical weight of Hanken Grotesk.

## Layout & Spacing

The layout utilizes a **12-column Fixed Grid** for desktop and a **4-column Fluid Grid** for mobile. 

- **Rhythm:** Spacing follows an 8px base unit. Component internal padding should favor the horizontal axis (e.g., 16px top/bottom, 24px left/right) to reflect the wide aspect of Iwate's horizontal landscapes.
- **Margins:** Desktop margins are generous (80px+) to evoke the vastness of the region, while mobile margins are tighter (16px) to maximize data density for users on the move.
- **Breakpoints:** 
  - Mobile: < 600px
  - Tablet: 600px - 1024px
  - Desktop: > 1024px

## Elevation & Depth

This design system uses **Tonal Layering** instead of heavy drop shadows to define hierarchy, preventing visual "mud" in low-light interfaces.

- **Level 0 (Base):** Neutral Slate surface colors (#F8FAFC/Background).
- **Level 1 (Cards):** Pure White with a 1px Slate outline (#747781) at 10% opacity. 
- **Level 2 (Modals/Pop-overs):** Pure White with a soft, tinted Blue shadow (Blur: 20px, Y: 10px, Opacity: 8% using #0076FE).
- **Interactive Depth:** Depth is often indicated by "cut-outs" or color shifts rather than stacking, maintaining a flat, engineered aesthetic.

## Shapes

The shape language is defined by **Balanced Rounding**.

- **Corner Radius:** We use a "Rounded" (0.5rem) radius for standard UI elements. This keeps the interface feeling "modern" and accessible while maintaining its technical roots.
- **Hexagonal Motif:** Reserved for high-level brand moments, profile avatars, and status badges. The 120-degree angles of the hexagon should be reflected in iconography.
- **Buttons:** Noticeably rounded (8px) to provide a tactile, modern feel suitable for a utility-focused application.

## Components

**Buttons**
- **Primary:** Solid Vivid Blue (#0076FE) with white Hanken Grotesk Bold text. 8px border radius.
- **Secondary:** Steel Blue (#5A76B2) containers or 2px outlines.
- **Action:** Safety Orange (#D55300) backgrounds for high-priority alerts or triggers.

**Cards (The "Ice Block")**
- Cards use a 1px border (#747781 at 10% opacity) and 0.5rem corner radius. 
- In Iwate context (e.g., Road Conditions), cards may feature a hexagonal icon container in the top-left corner.

**Input Fields**
- Fully boxed with an 8px radius and a 1px stroke. Active state uses a 2px Vivid Blue (#0076FE) border.

**Chips & Status Indicators**
- Used for weather alerts (e.g., "Heavy Snow," "Black Ice"). 
- These should be hexagonal-capped (the left and right ends follow the 120-degree angle of a hexagon) rather than pill-shaped, using the Safety Orange (#D55300) for high urgency.

**Navigation**
- Top-anchored with a high-blur backdrop filter (Glassmorphism) to ensure visibility against scrolling map content, utilizing the Slate neutral for text and icons.