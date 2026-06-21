import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.*;
import java.util.List;

public class GraphPanel extends JPanel {

    private ResourceAllocationGraph rag;

    public GraphPanel(ResourceAllocationGraph rag) {
        this.rag = rag;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Map<String, Point> positions = createLayout();

        drawEdges(g2, positions);
        drawNodes(g2, positions);
    }

    private Map<String, Point> createLayout() {

        Map<String, Point> pos = new HashMap<>();

        List<String> processes = new ArrayList<>();
        List<String> resources = new ArrayList<>();

        for (String node : rag.getNodes()) {

            if (node.startsWith("P"))
                processes.add(node);
            else
                resources.add(node);
        }

        Collections.sort(processes);
        Collections.sort(resources);

        int processX = 80;
        int resourceX = getWidth() - 220;

        int startY = 60;
        int gap = 120;

        for (int i = 0; i < processes.size(); i++) {

            pos.put(
                    processes.get(i),
                    new Point(
                            processX,
                            startY + (i * gap)
                    )
            );
        }

        for (int i = 0; i < resources.size(); i++) {

            pos.put(
                    resources.get(i),
                    new Point(
                            resourceX,
                            startY + (i * gap)
                    )
            );
        }

        return pos;
    }

    private void drawNodes(Graphics2D g2,
                           Map<String, Point> pos) {

        Color blue = new Color(37, 99, 235);

        g2.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18));

        for (String node : pos.keySet()) {

            Point p = pos.get(node);

            if (node.startsWith("P")) {

                g2.setColor(new Color(219, 234, 254));

                g2.fillOval(
                        p.x,
                        p.y,
                        80,
                        80);

                g2.setColor(blue);

                g2.setStroke(
                        new BasicStroke(3));

                g2.drawOval(
                        p.x,
                        p.y,
                        80,
                        80);

                FontMetrics fm =
                        g2.getFontMetrics();

                int tx =
                        p.x +
                        (80 - fm.stringWidth(node)) / 2;

                int ty =
                        p.y + 45;

                g2.drawString(
                        node,
                        tx,
                        ty);
            }

            else {

                g2.setColor(
                        new Color(
                                219,
                                234,
                                254));

                g2.fillRoundRect(
                        p.x,
                        p.y,
                        100,
                        55,
                        15,
                        15);

                g2.setColor(blue);

                g2.setStroke(
                        new BasicStroke(3));

                g2.drawRoundRect(
                        p.x,
                        p.y,
                        100,
                        55,
                        15,
                        15);

                FontMetrics fm =
                        g2.getFontMetrics();

                int tx =
                        p.x +
                        (100 - fm.stringWidth(node)) / 2;

                int ty =
                        p.y + 33;

                g2.drawString(
                        node,
                        tx,
                        ty);
            }
        }
    }

    private void drawEdges(Graphics2D g2,
                           Map<String, Point> pos) {

        Random random =
                new Random(5);

        for (Map.Entry<String, List<String>> entry :
                rag.getGraph().entrySet()) {

            String from =
                    entry.getKey();

            for (String to :
                    entry.getValue()) {

                Point p1 =
                        pos.get(from);

                Point p2 =
                        pos.get(to);

                if (p1 == null ||
                        p2 == null)
                    continue;

                if (rag.isDeadlockEdge(from, to)) {

                    g2.setColor(Color.RED);

                    g2.setStroke(
                            new BasicStroke(
                                    4f));
                }

                else {

                    g2.setColor(
                            new Color(
                                    50 + random.nextInt(100),
                                    100 + random.nextInt(100),
                                    255));

                    g2.setStroke(
                            new BasicStroke(
                                    2.5f));
                }

                int startX;
                int startY;
                int endX;
                int endY;

                if (from.startsWith("P")) {

                    startX =
                            p1.x + 80;

                    startY =
                            p1.y + 40;

                    endX =
                            p2.x;

                    endY =
                            p2.y + 27;
                }

                else {

                    startX =
                            p1.x;

                    startY =
                            p1.y + 27;

                    endX =
                            p2.x + 40;

                    endY =
                            p2.y + 40;
                }

                drawArrow(
                        g2,
                        startX,
                        startY,
                        endX,
                        endY);
            }
        }
    }

    private void drawArrow(Graphics2D g,
                           int x1,
                           int y1,
                           int x2,
                           int y2) {

        g.drawLine(
                x1,
                y1,
                x2,
                y2);

        double phi =
                Math.toRadians(30);

        int barb = 14;

        double dy =
                y2 - y1;

        double dx =
                x2 - x1;

        double theta =
                Math.atan2(dy, dx);

        double rho =
                theta + phi;

        for (int i = 0; i < 2; i++) {

            double x =
                    x2 -
                    barb *
                    Math.cos(rho);

            double y =
                    y2 -
                    barb *
                    Math.sin(rho);

            g.draw(
                    new Line2D.Double(
                            x2,
                            y2,
                            x,
                            y));

            rho =
                    theta - phi;
        }
    }
}