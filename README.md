# JFrame — Ventas UI

A Java Swing desktop application featuring a custom-styled **Ventas** (Sales) search window with a metallic gradient button and polished rounded UI components.

---

## Screenshot

> *(Add a screenshot of the running window here)*

---

## Features

- **Custom `MetalButton`** — a `JButton` subclass painted with a top-to-bottom gradient, inner highlight, drop shadow, and rounded corners for a metallic finish.
- **`RoundedBorder`** — a custom `Border` implementation using antialiased `drawRoundRect` for smooth, clean edges.
- **Ventas window** — a 620×320 `JFrame` with a `Cliente:` label, a `JTextField` for input, and a `Buscar` (Search) button, all laid out with `GroupLayout`.
- **`FocusTraversalOnArray`** — a cyclic keyboard focus policy that moves focus through UI components in a defined order.

---

## Project Structure

```
src/
├── Venta/
│   └── Venta.java                        # Main JFrame with all UI components
└── org/eclipse/wb/swing/
    └── FocusTraversalOnArray.java        # Custom cyclic focus traversal policy
```

---

## Requirements

- **Java 8+**
- [JGoodies Forms](https://www.jgoodies.com/freeware/libraries/forms/) — used for `DefaultComponentFactory`
- [MigLayout](https://www.miglayout.com/) — imported (available for future layouts)
- **Eclipse WindowBuilder** *(optional)* — for visual GUI editing

---

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/SoNataLiia/JFrame.git
cd JFrame
```

### 2. Add dependencies to your classpath

Download and add the following `.jar` files to your project:

| Library | Download |
|---|---|
| `jgoodies-forms-*.jar` | [jgoodies.com](https://www.jgoodies.com/freeware/libraries/forms/) |
| `miglayout-*.jar` | [miglayout.com](https://www.miglayout.com/) |

In Eclipse: right-click project → **Build Path** → **Add External JARs**.

### 3. Run the application

Run `Venta.java` directly. The `main` method launches the window:

```java
public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
        Venta frame = new Venta();
        frame.setVisible(true);
    });
}
```

---

## How It Works

### MetalButton

A custom `JButton` that overrides `paintComponent` to draw:
1. A light-to-dark vertical gradient as the base fill
2. A semi-transparent white highlight on the upper half
3. A subtle bottom shadow line
4. A rounded gray border

### RoundedBorder

Implements the `Border` interface and uses `Graphics2D` with antialiasing to draw a smooth rounded rectangle border.

### FocusTraversalOnArray

Provides cyclic Tab/Shift+Tab navigation through a fixed array of components, skipping any that are disabled or not visible.

---

## License

This project is open source. See [LICENSE](LICENSE) for details.
