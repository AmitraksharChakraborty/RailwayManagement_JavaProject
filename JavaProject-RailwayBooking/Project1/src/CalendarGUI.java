import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.YearMonth;

public class CalendarGUI {
    JFrame frame;
    JPanel panel;
    JLabel monthLabel;
    int year, month;

    public CalendarGUI() {
        frame = new JFrame("Simple Calendar");
        panel = new JPanel(new GridLayout(0, 7));
        frame.setSize(400, 300);

        LocalDate now = LocalDate.now();
        year = now.getYear();
        month = now.getMonthValue();

        monthLabel = new JLabel("", JLabel.CENTER);

        JButton prev = new JButton("<");
        prev.addActionListener(e -> {
            if (month == 1) {
                month = 12;
                year--;
            } else {
                month--;
            }
            updateCalendar();
        });

        JButton next = new JButton(">");
        next.addActionListener(e -> {
            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
            updateCalendar();
        });

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(prev, BorderLayout.WEST);
        topPanel.add(monthLabel, BorderLayout.CENTER);
        topPanel.add(next, BorderLayout.EAST);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        updateCalendar();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private void updateCalendar() {
        panel.removeAll();
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (String day : days) {
            panel.add(new JLabel(day, JLabel.CENTER));
        }

        YearMonth ym = YearMonth.of(year, month);
        LocalDate firstDay = ym.atDay(1);
        int startDay = firstDay.getDayOfWeek().getValue() % 7;
        int daysInMonth = ym.lengthOfMonth();

        for (int i = 0; i < startDay; i++) {
            panel.add(new JLabel(""));
        }

        for (int i = 1; i <= daysInMonth; i++) {
            panel.add(new JLabel(String.valueOf(i), JLabel.CENTER));
        }

        monthLabel.setText(ym.getMonth() + " " + year);
        panel.revalidate();
        panel.repaint();
    }

    public static void main(String[] args) {
        new CalendarGUI();
    }
}

