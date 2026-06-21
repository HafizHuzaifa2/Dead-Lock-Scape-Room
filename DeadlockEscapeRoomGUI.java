import javax.swing.*;
import java.awt.*;

public class DeadlockEscapeRoomGUI extends JFrame {

    private ResourceAllocationGraph rag;
    private GraphPanel graphPanel;
    private JTextArea logs;

    public DeadlockEscapeRoomGUI() {

        rag = new ResourceAllocationGraph();

        setTitle("Deadlock Escape Room");
        setSize(1200,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root =
                new JPanel(new BorderLayout(10,10));

        root.setBorder(
                BorderFactory.createEmptyBorder(
                        10,10,10,10));

        JLabel title =
                new JLabel(
                        "Deadlock Escape Room",
                        JLabel.CENTER);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24));

        root.add(title,
                BorderLayout.NORTH);

        JPanel left =
                new JPanel(
                        new GridLayout(
                                6,1,10,10));

        JButton addP =
                new JButton("Add Process");

        JButton addR =
                new JButton("Add Resource");

        JButton allocate =
                new JButton("Allocate");

        JButton request =
                new JButton("Request");

        JButton check =
                new JButton("Check Deadlock");

        JButton clear =
                new JButton("Clear Logs");

        left.add(addP);
        left.add(addR);
        left.add(allocate);
        left.add(request);
        left.add(check);
        left.add(clear);

        root.add(left,
                BorderLayout.WEST);

        graphPanel =
                new GraphPanel(rag);

        root.add(graphPanel,
                BorderLayout.CENTER);

        logs =
                new JTextArea();

        logs.setEditable(false);

        logs.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        14));

        JScrollPane scroll =
                new JScrollPane(logs);

        scroll.setPreferredSize(
                new Dimension(100,140));

        root.add(scroll,
                BorderLayout.SOUTH);

        add(root);

        addP.addActionListener(e -> {

            String p =
                    JOptionPane.showInputDialog(
                            "Process ID (P1)");

            if(p!=null) {

                rag.addNode(p);

                log("Process Added : "+p);

                graphPanel.repaint();
            }
        });

        addR.addActionListener(e -> {

            String r =
                    JOptionPane.showInputDialog(
                            "Resource ID (R1)");

            if(r!=null) {

                rag.addNode(r);

                log("Resource Added : "+r);

                graphPanel.repaint();
            }
        });

        allocate.addActionListener(e -> {

            String r =
                    JOptionPane.showInputDialog(
                            "Resource");

            String p =
                    JOptionPane.showInputDialog(
                            "Allocated To");

            if(r!=null && p!=null) {

                rag.addEdge(r,p);

                log(r+" -> "+p);

                graphPanel.repaint();
            }
        });

        request.addActionListener(e -> {

            String p =
                    JOptionPane.showInputDialog(
                            "Process");

            String r =
                    JOptionPane.showInputDialog(
                            "Requested Resource");

            if(p!=null && r!=null) {

                rag.addEdge(p,r);

                log(p+" -> "+r);

                graphPanel.repaint();
            }
        });

        check.addActionListener(e -> {

            if(rag.hasDeadlock()) {

                JOptionPane.showMessageDialog(
                        this,
                        "DEADLOCK DETECTED",
                        "Warning",
                        JOptionPane.ERROR_MESSAGE);

                log("DEADLOCK DETECTED");
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "SAFE STATE");

                log("SAFE STATE");
            }

            graphPanel.repaint();
        });

        clear.addActionListener(
                e -> logs.setText(""));
    }

    private void log(String msg) {
        logs.append(msg+"\n");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new DeadlockEscapeRoomGUI()
                        .setVisible(true));
    }
}