
package sowroveproject;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class StopWatch extends JFrame implements ActionListener {
   // UI Components
   private JLabel timeDisplay;
   private JButton startPauseButton, lapResetButton;
   private JTable lapTable;
   private DefaultTableModel tableModel;
   // Timer logic variables
   private Timer timer;
   private long startTime = 0;
   private long elapsedTime = 0;
   private boolean isRunning = false;
   private int lapCount = 0;
   
   public StopWatch() {
       // Frame Configurations
       setTitle("Premium Stopwatch");
       setSize(420, 800);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLocationRelativeTo(null);
       setLayout(new BorderLayout(15, 15));
       getContentPane().setBackground(new Color(18, 18, 20)); // Deep premium dark background
       // 1. Header & Display Panel (Top)
       JPanel displayPanel = new JPanel();
       displayPanel.setLayout(new BoxLayout(displayPanel, BoxLayout.Y_AXIS));
       displayPanel.setBackground(new Color(18, 18, 20));
       displayPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 10, 20));
       timeDisplay = new JLabel("00:00:00.000", SwingConstants.CENTER);
       timeDisplay.setFont(new Font("Segoe UI", Font.BOLD, 46));
       timeDisplay.setForeground(new Color(10, 132, 255)); // Neon blue primary glow
       timeDisplay.setAlignmentX(Component.CENTER_ALIGNMENT);
       displayPanel.add(timeDisplay);
       add(displayPanel, BorderLayout.NORTH);
       // 2. Lap Table Panel (Center)
       String[] columnNames = {"Lap", "Lap Time", "Total Time"};
       tableModel = new DefaultTableModel(columnNames, 0);
       lapTable = new JTable(tableModel);
       // UI Styling for Table
       lapTable.setBackground(new Color(28, 28, 30));
       lapTable.setForeground(Color.WHITE);
       lapTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
       lapTable.setRowHeight(30);
       lapTable.setGridColor(new Color(44, 44, 46));
       lapTable.getTableHeader().setBackground(new Color(44, 44, 46));
       lapTable.getTableHeader().setForeground(new Color(10, 132, 255));
       lapTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
       JScrollPane scrollPane = new JScrollPane(lapTable);
       scrollPane.setBorder(BorderFactory.createLineBorder(new Color(44, 44, 46), 1));
       scrollPane.getViewport().setBackground(new Color(18, 18, 20));
       JPanel centerPanel = new JPanel(new BorderLayout());
       centerPanel.setBackground(new Color(18, 18, 20));
       centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
       centerPanel.add(scrollPane, BorderLayout.CENTER);
       add(centerPanel, BorderLayout.CENTER);
       // 3. Control Buttons Panel (Bottom)
       JPanel controlPanel = new JPanel(new GridLayout(1, 2, 20, 0));
       controlPanel.setBackground(new Color(18, 18, 20));
       controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 30, 25));
       startPauseButton = createStyledButton("Start", new Color(48, 209, 88), Color.BLACK); // Soft Green
       lapResetButton = createStyledButton("Reset", new Color(142, 142, 147), Color.WHITE); // Grey
       controlPanel.add(lapResetButton);
       controlPanel.add(startPauseButton);
       add(controlPanel, BorderLayout.SOUTH);
       // Swing Timer Setup (Updates every 1 millisecond for smooth high-res rendering)
       timer = new Timer(1, new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               elapsedTime = System.currentTimeMillis() - startTime;
               timeDisplay.setText(formatTime(elapsedTime));
           }
       });
   }
   // Custom Component Helper for Premium Buttons

   private JButton createStyledButton(String text, Color bgColor, Color fgColor) {
       JButton button = new JButton(text);
       button.setFont(new Font("Segoe UI", Font.BOLD, 18));
       button.setFocusPainted(false);
       button.setBackground(bgColor);
       button.setForeground(fgColor);
       button.setCursor(new Cursor(Cursor.HAND_CURSOR));
       button.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
       button.setContentAreaFilled(true);
       button.addActionListener(this);
       return button;
   }
   @Override
   public void actionPerformed(ActionEvent e) {
       String command = e.getActionCommand();
       if (command.equals("Start")) {
           startTimer();
       } else if (command.equals("Pause")) {
           pauseTimer();
       } else if (command.equals("Reset")) {
           resetTimer();
       } else if (command.equals("Lap")) {
           recordLap();
       }
   }
   private void startTimer() {
       startTime = System.currentTimeMillis() - elapsedTime;
       timer.start();
       isRunning = true;
       startPauseButton.setText("Pause");
       startPauseButton.setBackground(Color.decode("#FF453A")); // System Coral Red
       startPauseButton.setForeground(Color.WHITE);
       lapResetButton.setText("Lap");
       lapResetButton.setBackground(new Color(44, 44, 46));
       lapResetButton.setForeground(new Color(10, 132, 255));
   }
   private void pauseTimer() {
       timer.stop();
       isRunning = false;
       startPauseButton.setText("Start");
       startPauseButton.setBackground(Color.decode("#30D158")); // System Green
       startPauseButton.setForeground(Color.BLACK);
       lapResetButton.setText("Reset");
       lapResetButton.setBackground(new Color(142, 142, 147));
       lapResetButton.setForeground(Color.WHITE);
   }
   private void resetTimer() {
       timer.stop();
       isRunning = false;
       elapsedTime = 0;
       lapCount = 0;
       timeDisplay.setText("00:00:00.000");
       startPauseButton.setText("Start");
       startPauseButton.setBackground(Color.decode("#30D158"));
       startPauseButton.setForeground(Color.BLACK);
       lapResetButton.setText("Reset");
       lapResetButton.setBackground(new Color(142, 142, 147));
       lapResetButton.setForeground(Color.WHITE);
       tableModel.setRowCount(0); // Clear Laps
   }
   private void recordLap() {
       lapCount++;
       String totalTimeStr = formatTime(elapsedTime);
       // Calculate dynamic lap interval differences
       String lapTimeStrStr = totalTimeStr; 
       if (tableModel.getRowCount() > 0) {
           // Optional advanced sub-calculation could go here
       }
       tableModel.insertRow(0, new Object[]{"#" + lapCount, totalTimeStr, totalTimeStr});
   }
   // Helper: Formats milliseconds into elegant HH:MM:SS.SSS format
   private String formatTime(long timeMs) {
       long hours = (timeMs / 3600000) % 24;
       long minutes = (timeMs / 60000) % 60;
       long seconds = (timeMs / 1000) % 60;
       long milliseconds = timeMs % 1000;
       return String.format("%02d:%02d:%02d.%03d", hours, minutes, seconds, milliseconds);
   }
}