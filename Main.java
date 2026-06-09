package sowroveproject;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
  public static void main(String[] args) {
    try {
      UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
    } catch (Exception ignored) {
      System.out.println(ignored);
    }

    // start the watch
    SwingUtilities.invokeLater(() -> {
      new StopWatch().setVisible(true);
    });
  }
}
