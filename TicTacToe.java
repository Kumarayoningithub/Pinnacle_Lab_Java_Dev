import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {

    JButton buttons[][] = new JButton[3][3];
    boolean playerX = true;
    int moves = 0;

    TicTacToe(){

        setTitle("Tic Tac Toe");

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width / 2, screenSize.height / 2);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3,3));

        Font font = new Font("Arial", Font.BOLD, 60);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){

                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(font);
                buttons[i][j].addActionListener(this);

                add(buttons[i][j]);
            }
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        JButton clicked = (JButton)e.getSource();

        if(!clicked.getText().equals(""))
            return;

        if(playerX){
            clicked.setText("X");
        }else{
            clicked.setText("O");
        }

        playerX = !playerX;
        moves++;

        checkWinner();
    }

    void checkWinner(){

        String winner = "";


        for(int i=0;i<3;i++){
            if(!buttons[i][0].getText().equals("") &&
                    buttons[i][0].getText().equals(buttons[i][1].getText()) &&
                    buttons[i][1].getText().equals(buttons[i][2].getText())){

                winner = buttons[i][0].getText();
            }
        }


        for(int j=0;j<3;j++){
            if(!buttons[0][j].getText().equals("") &&
                    buttons[0][j].getText().equals(buttons[1][j].getText()) &&
                    buttons[1][j].getText().equals(buttons[2][j].getText())){

                winner = buttons[0][j].getText();
            }
        }


        if(!buttons[0][0].getText().equals("") &&
                buttons[0][0].getText().equals(buttons[1][1].getText()) &&
                buttons[1][1].getText().equals(buttons[2][2].getText())){

            winner = buttons[0][0].getText();
        }

        if(!buttons[0][2].getText().equals("") &&
                buttons[0][2].getText().equals(buttons[1][1].getText()) &&
                buttons[1][1].getText().equals(buttons[2][0].getText())){

            winner = buttons[0][2].getText();
        }

        if(!winner.equals("")){
            JOptionPane.showMessageDialog(this, winner + " Wins!");
            resetGame();
        }
        else if(moves == 9){
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        }
    }

    void resetGame(){

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                buttons[i][j].setText("");
            }
        }

        playerX = true;
        moves = 0;
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}