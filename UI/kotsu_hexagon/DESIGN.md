---
name: KOTSU² HEXAGON
colors:
  surface: '#f7f9fc'
  surface-dim: '#d8dadd'
  surface-bright: '#f7f9fc'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f2f4f7'
  surface-container: '#eceef1'
  surface-container-high: '#e6e8eb'
  surface-container-highest: '#e0e3e6'
  on-surface: '#191c1e'
  on-surface-variant: '#454652'
  inverse-surface: '#2d3133'
  inverse-on-surface: '#eff1f4'
  outline: '#767683'
  outline-variant: '#c6c5d4'
  surface-tint: '#4c56af'
  primary: '#000666'
  on-primary: '#ffffff'
  primary-container: '#1a237e'
  on-primary-container: '#8690ee'
  inverse-primary: '#bdc2ff'
  secondary: '#526069'
  on-secondary: '#ffffff'
  secondary-container: '#d3e2ed'
  on-secondary-container: '#56656e'
  tertiary: '#2c1600'
  on-tertiary: '#ffffff'
  tertiary-container: '#492800'
  on-tertiary-container: '#dc8200'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#e0e0ff'
  primary-fixed-dim: '#bdc2ff'
  on-primary-fixed: '#000767'
  on-primary-fixed-variant: '#343d96'
  secondary-fixed: '#d6e5ef'
  secondary-fixed-dim: '#bac9d3'
  on-secondary-fixed: '#0f1d25'
  on-secondary-fixed-variant: '#3b4951'
  tertiary-fixed: '#ffdcbe'
  tertiary-fixed-dim: '#ffb870'
  on-tertiary-fixed: '#2c1600'
  on-tertiary-fixed-variant: '#693c00'
  background: '#f7f9fc'
  on-background: '#191c1e'
  surface-variant: '#e0e3e6'
typography:
  headline-lg:
    fontFamily: Hanken Grotesk
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
    letterSpacing: -0.02em
  headline-md:
    fontFamily: Hanken Grotesk
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
    letterSpacing: -0.01em
  headline-sm:
    fontFamily: Hanken Grotesk
    fontSize: 20px
    fontWeight: '600'
    lineHeight: 28px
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
  body-sm:
    fontFamily: Hanken Grotesk
    fontSize: 14px
    fontWeight: '400'
    lineHeight: 20px
  label-md:
    fontFamily: JetBrains Mono
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.02em
  label-sm:
    fontFamily: JetBrains Mono
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.05em
  headline-lg-mobile:
    fontFamily: Hanken Grotesk
    fontSize: 28px
    fontWeight: '700'
    lineHeight: 36px
rounded:
  sm: 0.125rem
  DEFAULT: 0.25rem
  md: 0.375rem
  lg: 0.5rem
  xl: 0.75rem
  full: 9999px
spacing:
  unit: 4px
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
  margin-mobile: 16px
  gutter-mobile: 12px
---

## Brand & Style

The design system is built for a winter traffic and road management application designed to ensure safety in harsh conditions. The brand personality is **reliable, vigilant, and systematic**. It evokes a sense of calm clarity—like a crisp winter morning—while maintaining the high-alert functionality required for safety-critical information.

The design style is **Modern Corporate with a Geometric Twist**. It utilizes a clean flat design language prioritized for extreme legibility under varying light conditions (e.g., glare from snow). The "Hexagon" motif is integrated as a structural element, symbolizing strength, connectivity, and the modular nature of road data. Subtle hexagonal patterns are used in background watermarks and container shapes to create a distinctive visual identity without compromising information density.

## Colors

The palette is optimized for high contrast and immediate recognition of road hazards.

- **Corporate Navy (#1A237E):** The primary color, used for core UI framing, headers, and primary actions. It provides a grounded, authoritative feel.
- **Snow Blue (#E3F2FD):** The secondary color, used for large surfaces, card backgrounds, and secondary interactive elements. It mimics the clarity of winter ice.
- **Safety Orange (#FF9800):** The primary accent for cautionary information, warnings, and active roadwork status.
- **Alert Red (#F44336):** Reserved strictly for critical danger, road closures, and emergency notifications.
- **Background White (#FFFFFF):** A clean, stark base to maximize contrast with text and status indicators.

## Typography

The system utilizes **Hanken Grotesk** for its sharp, contemporary character and exceptional legibility at various weights. Its geometric structure aligns with the hexagonal brand motif.

**JetBrains Mono** is introduced for labels and data-heavy strings (such as coordinates, road numbers, and timestamps) to provide a "technical/utility" feel that distinguishes static data from interactive UI text. 

For mobile devices, headline sizes are slightly reduced to maintain hierarchy within narrow viewports. High weight (700) is used for critical status updates to ensure they are the first thing a user sees.

## Layout & Spacing

This design system uses a **Fluid Grid** model optimized for mobile use. 
- **Base Unit:** A 4px baseline grid ensures consistent vertical rhythm.
- **Mobile Grid:** A 4-column layout for standard mobile views, expanding to 6 columns for large-format handsets or landscape orientation.
- **Safe Zones:** Generous 16px side margins are maintained to ensure content isn't obscured by phone cases or screen curves.
- **Touch Targets:** Minimum touch target size of 48x48px for all interactive elements, acknowledging that users may be wearing gloves or operating in cold environments.

## Elevation & Depth

To maintain a "Modern Flat" aesthetic, the system avoids heavy drop shadows. Instead, it uses **Tonal Layering** and **Low-Contrast Outlines**:

- **Tier 1 (Surface):** The main background (#FFFFFF).
- **Tier 2 (Container):** Cards and sections use Snow Blue (#E3F2FD) with a subtle 1px border in a slightly darker blue shade to define boundaries.
- **Tier 3 (Overlay):** High-priority alerts use a slight ambient shadow (0px 4px 12px, 5% opacity Navy) only to distinguish them from the base layout during modal interactions.
- **Active States:** Subtle inset glows or a shift to Corporate Navy indicate pressed or active states.

## Shapes

The shape language is **Technical and Soft-Geometric**. 
- **Corner Radius:** A consistent "Soft" (0.25rem/4px) radius is used for primary buttons and input fields to maintain a professional, slightly rigid look.
- **Hexagonal Elements:** The hexagon is the primary container for status icons (e.g., a "Road Closed" icon sits inside a hexagonal badge). 
- **Large Cards:** Use a 12px (rounded-lg) radius to feel more approachable and modern.

## Components

- **Buttons:** Primary buttons are solid Corporate Navy with white text. Secondary buttons use a Snow Blue fill with Navy text. Emergency buttons (Report Hazard) use Safety Orange.
- **Hex-Badges:** Small status indicators (Level of Snowfall, Wind Speed) should be housed in hexagonal frames.
- **Alert Cards:** Prominent cards with a thick 4px left-hand border in Safety Orange or Alert Red to denote urgency.
- **Input Fields:** Flat styling with a 1px border (#CFD8DC). Focused states use a 2px Corporate Navy border.
- **Data Lists:** High-density lists using JetBrains Mono for values. Every second row has a Snow Blue tint to improve scanability.
- **Navigation:** A bottom navigation bar using clean line icons, with the active state indicated by a Corporate Navy icon and a small hexagonal dot underneath.