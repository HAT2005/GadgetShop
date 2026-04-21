import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GadgetShop implements ActionListener
{
    private JFrame frame;
    private JPanel panel;

    private JLabel modelLabel, priceLabel, weightLabel, sizeLabel, creditLabel, memoryLabel;
    private JLabel phoneLabel, durationLabel, downloadLabel, displayLabel;

    private JTextField modelField, priceField, weightField, sizeField, creditField, memoryField;
    private JTextField phoneField, durationField, downloadField, displayField;

    private JButton addMobileButton, addMP3Button, clearButton, displayAllButton;
    private JButton makeCallButton, downloadMusicButton;

    private ArrayList<Gadget> gadgets;

    public GadgetShop()
    {
        gadgets = new ArrayList<Gadget>();

        frame = new JFrame("Gadget Shop");
        panel = new JPanel();
        panel.setLayout(new GridLayout(16, 2, 10, 10));

        modelLabel = new JLabel("Model:");
        priceLabel = new JLabel("Price:");
        weightLabel = new JLabel("Weight:");
        sizeLabel = new JLabel("Size:");
        creditLabel = new JLabel("Initial Credit:");
        memoryLabel = new JLabel("Initial Memory:");
        phoneLabel = new JLabel("Phone Number:");
        durationLabel = new JLabel("Duration:");
        downloadLabel = new JLabel("Download Size:");
        displayLabel = new JLabel("Display Number:");

        modelField = new JTextField();
        priceField = new JTextField();
        weightField = new JTextField();
        sizeField = new JTextField();
        creditField = new JTextField();
        memoryField = new JTextField();
        phoneField = new JTextField();
        durationField = new JTextField();
        downloadField = new JTextField();
        displayField = new JTextField();

        addMobileButton = new JButton("Add Mobile");
        addMP3Button = new JButton("Add MP3");
        clearButton = new JButton("Clear");
        displayAllButton = new JButton("Display All");
        makeCallButton = new JButton("Make A Call");
        downloadMusicButton = new JButton("Download Music");

        addMobileButton.addActionListener(this);
        addMP3Button.addActionListener(this);
        clearButton.addActionListener(this);
        displayAllButton.addActionListener(this);
        makeCallButton.addActionListener(this);
        downloadMusicButton.addActionListener(this);

        panel.add(modelLabel);
        panel.add(modelField);
        panel.add(priceLabel);
        panel.add(priceField);
        panel.add(weightLabel);
        panel.add(weightField);
        panel.add(sizeLabel);
        panel.add(sizeField);
        panel.add(creditLabel);
        panel.add(creditField);
        panel.add(memoryLabel);
        panel.add(memoryField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(durationLabel);
        panel.add(durationField);
        panel.add(downloadLabel);
        panel.add(downloadField);
        panel.add(displayLabel);
        panel.add(displayField);

        panel.add(addMobileButton);
        panel.add(addMP3Button);
        panel.add(clearButton);
        panel.add(displayAllButton);
        panel.add(makeCallButton);
        panel.add(downloadMusicButton);

        frame.add(panel);
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public String getModel()
    {
        return modelField.getText();
    }

    public double getPrice()
    {
        return Double.parseDouble(priceField.getText());
    }

    public int getWeight()
    {
        return Integer.parseInt(weightField.getText());
    }

    public String getSize()
    {
        return sizeField.getText();
    }

    public int getCredit()
    {
        return Integer.parseInt(creditField.getText());
    }

    public int getMemory()
    {
        return Integer.parseInt(memoryField.getText());
    }

    public String getPhoneNumber()
    {
        return phoneField.getText();
    }

    public int getDuration()
    {
        return Integer.parseInt(durationField.getText());
    }

    public int getDownloadSize()
    {
        return Integer.parseInt(downloadField.getText());
    }

    public int getDisplayNumber()
    {
        int displayNumber = -1;

        try
        {
            displayNumber = Integer.parseInt(displayField.getText());

            if (displayNumber < 0 || displayNumber >= gadgets.size())
            {
                JOptionPane.showMessageDialog(frame, "Display number is out of range.");
                displayNumber = -1;
            }
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(frame, "Display number must be an integer.");
        }

        return displayNumber;
    }

    public void addMobile()
    {
        try
        {
            String model = getModel();
            double price = getPrice();
            int weight = getWeight();
            String size = getSize();
            int credit = getCredit();

            Mobile mobile = new Mobile(model, price, weight, size, credit);
            gadgets.add(mobile);

            JOptionPane.showMessageDialog(frame, "Mobile added successfully.");
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(frame, "Please enter valid values.");
        }
    }

    public void addMP3()
    {
        try
        {
            String model = getModel();
            double price = getPrice();
            int weight = getWeight();
            String size = getSize();
            int memory = getMemory();

            MP3 mp3 = new MP3(model, price, weight, size, memory);
            gadgets.add(mp3);

            JOptionPane.showMessageDialog(frame, "MP3 added successfully.");
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(frame, "Please enter valid values.");
        }
    }

    public void clearFields()
    {
        modelField.setText("");
        priceField.setText("");
        weightField.setText("");
        sizeField.setText("");
        creditField.setText("");
        memoryField.setText("");
        phoneField.setText("");
        durationField.setText("");
        downloadField.setText("");
        displayField.setText("");
    }

    public void displayAll()
    {
        for (int i = 0; i < gadgets.size(); i++)
        {
            System.out.println("Display Number: " + i);
            gadgets.get(i).display();
            System.out.println("-----------------------");
        }
    }

    public void makeCall()
    {
        int displayNumber = getDisplayNumber();

        if (displayNumber != -1)
        {
            Gadget gadget = gadgets.get(displayNumber);

            if (gadget instanceof Mobile)
            {
                String phoneNumber = getPhoneNumber();
                int duration = getDuration();
                ((Mobile) gadget).makeCall(phoneNumber, duration);
            }
            else
            {
                JOptionPane.showMessageDialog(frame, "Selected gadget is not a mobile.");
            }
        }
    }

    public void downloadMusic()
    {
        int displayNumber = getDisplayNumber();

        if (displayNumber != -1)
        {
            Gadget gadget = gadgets.get(displayNumber);

            if (gadget instanceof MP3)
            {
                int downloadSize = getDownloadSize();
                ((MP3) gadget).downloadMusic(downloadSize);
            }
            else
            {
                JOptionPane.showMessageDialog(frame, "Selected gadget is not an MP3 player.");
            }
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == addMobileButton)
        {
            addMobile();
        }
        else if (e.getSource() == addMP3Button)
        {
            addMP3();
        }
        else if (e.getSource() == clearButton)
        {
            clearFields();
        }
        else if (e.getSource() == displayAllButton)
        {
            displayAll();
        }
        else if (e.getSource() == makeCallButton)
        {
            makeCall();
        }
        else if (e.getSource() == downloadMusicButton)
        {
            downloadMusic();
        }
    }

    public static void main(String[] args)
    {
        new GadgetShop();
    }
}