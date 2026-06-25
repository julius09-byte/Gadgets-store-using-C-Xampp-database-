import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JWindow {
    private final JProgressBar progressBar = new JProgressBar(0, 100);
    private final JLabel statusLabel = new JLabel("Starting...");

    public SplashScreen(int width, int height) {
        setSize(width, height);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Gadgets Store", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel subtitle = new JLabel("Loading, please wait...", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        progressBar.setStringPainted(true);
        progressBar.setPreferredSize(new Dimension(width - 40, 25));
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        bottom.add(statusLabel, BorderLayout.NORTH);
        bottom.add(progressBar, BorderLayout.SOUTH);

        panel.add(title, BorderLayout.NORTH);
        panel.add(subtitle, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        add(panel);
    }

    public void startAndShow(Runnable onFinished) {
        setVisible(true);

        SwingWorker<Void, Integer> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                // Simulate startup tasks
                for (int i = 0; i <= 100; i += 5) {
                    Thread.sleep(120); // simulate work
                    publish(i);
                }
                return null;
            }

            @Override
            protected void process(java.util.List<Integer> chunks) {
                int val = chunks.get(chunks.size() - 1);
                progressBar.setValue(val);
                statusLabel.setText("Loading... " + val + "%");
            }

            @Override
            protected void done() {
                setVisible(false);
                dispose();
                SwingUtilities.invokeLater(onFinished);
            }
        };

        worker.execute();
    }
}