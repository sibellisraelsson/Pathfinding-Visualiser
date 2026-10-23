package src.Controller;
import src.UI.Grid;
import src.Algorithm.BFS;
import src.Model.Node;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import javax.swing.Timer;

/**
 * Controls animated Breadth-First Search (BFS) execution and visualization.
 *
 * This controller coordinates communication between the BFS algorithm
 * and the grid view by processing BFS steps with a Swing Timer and
 * handling visual updates through the {@link BFSListener} interface.
 *
 * Visited nodes are animated incrementally, and the final shortest path
 * is displayed step-by-step after the search completes.
 *
 * AI was used as support for:
 * -guidance and explanation in how to create and use controllers, and java swing timers for the step-based
 * BFS-algorithm.
 */

public class BFSController implements BFSListener {
    private Grid view;
    private BFS bfs;
    private Timer timer;
    private Queue<Node> highlight = new LinkedList<>();

    /**
     * Creates a BFS controller responsible for managing BFS execution
     * and visual updates on the provided grid view.
     *
     * @param view grid used for rendering BFS exploration and paths
     */
    public BFSController(Grid view) {
        this.view = view;
        timer = new Timer(30, e -> update());
        this.bfs = new BFS(this, view);
    }

    /**
     * Starts a BFS search and begins the timed animation loop.
     *
     * Initializes BFS state with the given start and goal nodes,
     * then starts the controller timer to execute BFS step-by-step.
     *
     * @param start starting node of the search
     * @param goal  target node of the search
     */
    public void startBFS(Node start, Node goal) {
        bfs.initBFS(start, goal);
        timer.start();
    }

    /**
     * Executes one controller update cycle.
     *
     * Advances the BFS by one step, processes one pending UI highlight
     * from the animation queue, and stops the timer when the search is complete.
     */
    private void update() {
        boolean done = bfs.step();

        Node n = highlight.poll();
        if (n != null) {
            view.highlight(n);
        }

        if (done) {
            timer.stop();
        }
    }

    /**
     * Handles BFS visit events by enqueueing nodes for visual processing.
     *
     * @param node node that was visited during BFS execution
     */
        @Override
        public void onVisit (Node node){
            highlight.add(node);
        }

    /**
     * Receives the shortest path from BFS and animates it step-by-step.
     * Each node in the path is displayed sequentially using a Swing Timer.
     *
     * @param path linked list of nodes representing the shortest path
     */
        @Override
        public void onPathFound (LinkedList < Node > path) {

            Iterator<Node> it = path.iterator();
            Timer timer = new Timer(100, null); //timer without initial listened

            timer.addActionListener(e -> {
                if (it.hasNext()) {           //executes code for one node per tick
                    Node node = it.next();
                    view.showPath(node);
                } else {
                    timer.stop();
                    view.onVisualization(); // Re-enables the reset button.
                }
            });

            timer.start();
        }
    }