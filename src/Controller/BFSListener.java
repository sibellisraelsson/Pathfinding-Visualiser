package src.Controller;

import src.Model.Node;

import java.util.LinkedList;
import java.util.List;

/**
 * Listener interface for receiving BFS traversal and pathfinding events.
 *
 * Implementations are responsible for handling visualization or other
 * reactions when nodes are visited and when the shortest path is found.
 */
public interface BFSListener {

    /**
     * Called when a node is visited during BFS execution.
     *
     * @param node visited node
     */
    void onVisit(Node node);

    /**
     * Called when BFS reconstructs the shortest path to the goal node.
     *
     * @param path ordered list of nodes representing the shortest path
     */
    void onPathFound(LinkedList<Node> path);
}