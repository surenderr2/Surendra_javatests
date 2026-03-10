package com.example;
//To create window, buttons, labels (GUI)
import javax.swing.*;
//Layout, colors, fonts
import java.awt.*;
//Button click actions
import java.time.LocalDate;
//To get today’s date
import java.time.YearMonth;
//To know number of days in a month
import java.util.HashMap;
//To store festivals

//extends JFrame → our class is a window
public class AdvancedCalendar extends JFrame {

    private JComboBox<String> monthBox;
    private JComboBox<Integer> yearBox;
    private JPanel calendarPanel;
    private JLabel selectedDateLabel;
    private JButton[] dayButtons = new JButton[42];

    private int month;
    private int year;

    // Festival storage
    private HashMap<String,String> festivals = new HashMap<>();

    public AdvancedCalendar() {

        setTitle("Indian Festival Calendar");
        setSize(550,550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Add festivals (Fixed Dates)
        festivals.put("26-1", "Republic Day 🇮🇳");
        festivals.put("15-8", "Independence Day 🇮🇳");
        festivals.put("2-10", "Gandhi Jayanti");
        festivals.put("25-12", "Christmas 🎄");
        festivals.put("14-1", "Sankranti");
        festivals.put("14-11", "Children's Day");

        LocalDate today = LocalDate.now();
        month = today.getMonthValue();
        year = today.getYear();

        // -------- TOP PANEL --------
        JPanel topPanel = new JPanel();

        String[] months = {"January","February","March","April","May","June",
                "July","August","September","October","November","December"};

        monthBox = new JComboBox<>(months);
        monthBox.setSelectedIndex(month-1);

        Integer[] years = new Integer[201];
        for(int i=0;i<201;i++)
            years[i] = 1900+i;

        yearBox = new JComboBox<>(years);
        yearBox.setSelectedItem(year);

        topPanel.add(new JLabel("Month:"));
        topPanel.add(monthBox);
        topPanel.add(new JLabel("Year:"));
        topPanel.add(yearBox);

        add(topPanel,BorderLayout.NORTH);

        // -------- CALENDAR GRID --------
        calendarPanel = new JPanel(new GridLayout(7,7));
        add(calendarPanel,BorderLayout.CENTER);

        String[] days = {"Sun","Mon","Tue","Wed","Thu","Fri","Sat"};
        for(String d:days){
            JLabel lbl = new JLabel(d,JLabel.CENTER);
            lbl.setFont(new Font("Arial",Font.BOLD,14));
            calendarPanel.add(lbl);
        }

        for(int i=0;i<42;i++){
            dayButtons[i] = new JButton("");
            dayButtons[i].setFocusPainted(false);
            int index = i;
            dayButtons[i].addActionListener(e -> selectDate(index));
            calendarPanel.add(dayButtons[i]);
        }

        selectedDateLabel = new JLabel("Selected Date: ",JLabel.CENTER);
        selectedDateLabel.setFont(new Font("Arial",Font.BOLD,14));
        add(selectedDateLabel,BorderLayout.SOUTH);

        monthBox.addActionListener(e -> refresh());
        yearBox.addActionListener(e -> refresh());

        updateCalendar();
        setVisible(true);
    }

    private void refresh(){
        month = monthBox.getSelectedIndex()+1;
        year = (int)yearBox.getSelectedItem();
        updateCalendar();
    }

    private void updateCalendar(){

        YearMonth ym = YearMonth.of(year,month);
        int daysInMonth = ym.lengthOfMonth();
        LocalDate firstDay = ym.atDay(1);
        int startDay = firstDay.getDayOfWeek().getValue()%7;

        for(int i=0;i<42;i++){
            dayButtons[i].setText("");
            dayButtons[i].setBackground(null);
            dayButtons[i].setForeground(Color.BLACK);
        }

        for(int day=1; day<=daysInMonth; day++){

            int index = startDay+day-1;
            dayButtons[index].setText(String.valueOf(day));

            LocalDate today = LocalDate.now();

            // highlight today
            if(day==today.getDayOfMonth() && month==today.getMonthValue() && year==today.getYear())
                dayButtons[index].setBackground(Color.GREEN);

            // weekend red
            if(index%7==0 || index%7==6)
                dayButtons[index].setForeground(Color.RED);

            // highlight festival dates
            if(festivals.containsKey(day+"-"+month)){
                dayButtons[index].setBackground(Color.YELLOW);
            }
        }
    }

    private void selectDate(int index){

        if(dayButtons[index].getText().equals("")) return;

        String day = dayButtons[index].getText();
        String key = day+"-"+month;

        String festivalMsg = festivals.getOrDefault(key,"No Festival");

        selectedDateLabel.setText("Selected Date: "+day+"-"+month+"-"+year+
                " | "+festivalMsg);

        for(JButton b:dayButtons)
            b.setBackground(null);

        dayButtons[index].setBackground(Color.CYAN);
    }

    public static void main(String[] args) {
        new AdvancedCalendar();
    }
}
