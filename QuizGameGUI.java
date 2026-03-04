import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizGameGUI extends JFrame implements ActionListener {

    JLabel questionLabel;
    JRadioButton option1, option2, option3, option4;
    JButton nextButton;
    ButtonGroup group;

    int index = 0;
    int score = 0;

    String questions[] = {
            "What is the capital of India?",
            "Which company developed Java?",
            "Which keyword is used for inheritance in Java?",
            "Which data structure uses FIFO?",
            "Which language is used for Android development?"
    };

    String options[][] = {
            {"Mumbai", "Delhi", "Kolkata", "Chennai"},
            {"Microsoft", "Sun Microsystems", "Google", "Apple"},
            {"extends", "implements", "inherit", "super"},
            {"Stack", "Queue", "Tree", "Graph"},
            {"Java", "Python", "C++", "Swift"}
    };

    int answers[] = {1,1,0,1,0};

    QuizGameGUI(){

        setTitle("Quiz Game");


        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width / 2, screenSize.height / 2);


        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 24));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        add(questionLabel, BorderLayout.NORTH);


        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        option1.setFont(new Font("Arial", Font.PLAIN, 18));
        option2.setFont(new Font("Arial", Font.PLAIN, 18));
        option3.setFont(new Font("Arial", Font.PLAIN, 18));
        option4.setFont(new Font("Arial", Font.PLAIN, 18));

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        panel.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        panel.add(option1);
        panel.add(option2);
        panel.add(option3);
        panel.add(option4);

        add(panel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 18));
        nextButton.addActionListener(this);
        add(nextButton, BorderLayout.SOUTH);

        loadQuestion();

        setVisible(true);
    }

    void loadQuestion(){

        if(index == questions.length){
            JOptionPane.showMessageDialog(this,
                    "Quiz Finished!\nYour Score: " + score + " / " + questions.length);
            System.exit(0);
        }

        questionLabel.setText("Q" + (index+1) + ": " + questions[index]);

        option1.setText(options[index][0]);
        option2.setText(options[index][1]);
        option3.setText(options[index][2]);
        option4.setText(options[index][3]);

        group.clearSelection();
    }

    public void actionPerformed(ActionEvent e){

        int selected = -1;

        if(option1.isSelected()) selected = 0;
        if(option2.isSelected()) selected = 1;
        if(option3.isSelected()) selected = 2;
        if(option4.isSelected()) selected = 3;

        if(selected == answers[index]){
            score++;
        }

        index++;
        loadQuestion();
    }

    public static void main(String[] args) {
        new QuizGameGUI();
    }
}