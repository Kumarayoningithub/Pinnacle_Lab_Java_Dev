import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class NoteApp extends JFrame implements ActionListener {

    JTextArea textArea;
    JButton saveBtn, openBtn, clearBtn;

    NoteApp(){

        setTitle("Note Taking App");


        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width / 2, screenSize.height / 2);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 18));
        JScrollPane scroll = new JScrollPane(textArea);

        add(scroll, BorderLayout.CENTER);


        JPanel panel = new JPanel();

        saveBtn = new JButton("Save Note");
        openBtn = new JButton("Open Note");
        clearBtn = new JButton("Clear");

        saveBtn.addActionListener(this);
        openBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        panel.add(saveBtn);
        panel.add(openBtn);
        panel.add(clearBtn);

        add(panel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == saveBtn){
            saveNote();
        }

        if(e.getSource() == openBtn){
            openNote();
        }

        if(e.getSource() == clearBtn){
            textArea.setText("");
        }
    }

    void saveNote(){

        JFileChooser fileChooser = new JFileChooser();

        int option = fileChooser.showSaveDialog(this);

        if(option == JFileChooser.APPROVE_OPTION){

            File file = fileChooser.getSelectedFile();

            try{
                FileWriter writer = new FileWriter(file);
                writer.write(textArea.getText());
                writer.close();

                JOptionPane.showMessageDialog(this,"Note Saved Successfully");

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }

    void openNote(){

        JFileChooser fileChooser = new JFileChooser();

        int option = fileChooser.showOpenDialog(this);

        if(option == JFileChooser.APPROVE_OPTION){

            File file = fileChooser.getSelectedFile();

            try{
                BufferedReader reader = new BufferedReader(new FileReader(file));

                textArea.setText("");

                String line;

                while((line = reader.readLine()) != null){
                    textArea.append(line + "\n");
                }

                reader.close();

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new NoteApp();
    }
}