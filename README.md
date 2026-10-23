
# Pathfinder Visualizer

**An interactive Java application that visualizes the Breadth-First Search (BFS) pathfinding algorithm.**

Pathfinder Visualizer is a desktop application built with Java Swing. It demonstrates how Breadth-First Search explores a grid, navigates around obstacles, and discovers the shortest path between two selected nodes.

## Features

- **Interactive Grid:** Select a starting node and a destination using the mouse.
- **BFS Visualization:** Watch the algorithm progressively explore the grid.
- **Shortest Path:** Highlights the shortest path between two nodes.
- **Obstacle Navigation:** Navigate around predefined walls.
- **Reset Functionality:** Reset the visualization and select new nodes.
- **Graph-Based Implementation:** Separates the pathfinding algorithm from the graphical interface.

## Technologies

| Technology | Purpose |
|---|---|
| Java | Core application and pathfinding logic |
| Java Swing | Graphical user interface |
| Java AWT | Custom grid rendering and mouse interaction |
| Breadth-First Search | Graph traversal and shortest-path algorithm |

## How It Works

The application represents the grid as a graph, where each traversable cell corresponds to a node.

Breadth-First Search explores neighboring nodes level by level using a FIFO queue. Since each movement has an equal cost, BFS guarantees the shortest path in terms of the number of moves, provided a path exists.

### Using the Visualizer

1. Click an available cell to select the **start node**.
2. Click another available cell to select the **goal node**.
3. Press **Visualize** to start the BFS animation.
4. Watch the algorithm explore the grid and highlight the shortest path.
5. Press **Reset** to start a new visualization.

### Grid Colors

| Color | Meaning |
|---|---|
| 🟩 Green | Start node |
| 🟥 Red | Goal node |
| ⬛ Dark gray | Wall / obstacle |
| 🟦 Light blue | Visited node |
| 🟨 Yellow | Shortest path |
| ⬜ White | Unvisited cell |

## Getting Started

### Prerequisites

Make sure you have the following installed:

- **Java Development Kit (JDK 17 or newer)**
- **Git**
- **Visual Studio Code** with the *Extension Pack for Java* (recommended)

### 1. Clone the Repository

Open a terminal and run:

```bash
git clone <REPOSITORY_URL>
```

Replace `<REPOSITORY_URL>` with the HTTPS URL of this repository.

Navigate into the cloned project directory.

### 2. Open the Project

Open the project folder in Visual Studio Code.

Make sure the **Extension Pack for Java** is installed.

### 3. Run the Application

Navigate to:

`src/UI/Main.java`

Locate the `main()` method and click **Run** above it.

The Pathfinder Visualizer window should open automatically.

### Alternative: Run from the Terminal

Navigate to the repository root.

**macOS / Linux:**

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out src.UI.Main
```

**Windows (PowerShell):**

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem -Path src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -d out $files
java -cp out src.UI.Main
```

Run the application from the repository root so that image assets are loaded correctly.

## Project Structure

```text
src/
├── Algorithm/       # Breadth-First Search implementation
├── Controller/      # Connects algorithm and visualization
├── Model/           # Graph and node representations
├── UI/              # Swing interface and grid rendering
│   ├── Main.java
│   ├── HeaderPanel.java
│   ├── Grid.java
│   ├── ToolBarPanel.java
│   └── WallBuilder.java
└── assets/          # UI image resources
```

The project separates algorithm logic, data representation, and visualization to keep the code organized and maintainable.

## Author

Developed by **Alvin Lieden** as a personal Java programming project.
