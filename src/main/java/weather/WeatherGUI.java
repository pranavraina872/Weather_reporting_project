package weather;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import weather.WeatherReport;
import java.awt.color.*;
import javax.imageio.*;
import java.awt.font.*;

public class WeatherGUI {
    public static void main(String[] args) {

            // 1. frame
            JFrame frame = new JFrame("Rp Weather Reporting");
            frame.setSize(450, 700);
            frame.setLocationRelativeTo(null);
            frame.setLayout(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 2. Add a label and input field
            JLabel label = new JLabel("Enter City:");
            label.setBounds(80, 50, 100, 30);
            frame.add(label);

            JTextField cityInput = new JTextField();
            cityInput.setBounds(180, 60, 190, 40);
            frame.add(cityInput);

            // 3. Add the Button
            JButton btn = new JButton("Get Weather");
            btn.setBounds(140, 100, 170, 40);
            frame.add(btn);

            // 4. Add a display area for the report
            JTextArea display = new JTextArea();
            display.setBounds(40, 160, 370, 450);
            display.setEditable(false);
            frame.add(display);
            ImageIcon icon = new ImageIcon("src/main/java/weather/Bg.jpg");
            Image image = icon.getImage().getScaledInstance(450, 700, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(image);
            JLabel background = new JLabel(scaledIcon);
            background.setBounds(0, 0, 450, 700);
            frame.add(background);
            frame.setVisible(true);


            // 5. Button Logic
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    WeatherReport report = new WeatherReport();
                    // We call your existing method!
                    // Using "IN" as default country for now
                    String result = report.getWeatherData(cityInput.getText(), "", "IN");
                    display.setText(result);
                }
            });


            frame.setVisible(true);
        }
            }

        
