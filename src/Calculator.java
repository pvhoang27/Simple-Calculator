import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

    // 1. Khai báo các thành phần giao diện
    JFrame frame;
    JTextField textfield;
    JButton[] numberButtons = new JButton[10]; // Mảng chứa các nút số 0-9
    JButton[] functionButtons = new JButton[9]; // Mảng chứa các nút chức năng (tăng lên 9 để thêm nút Neg)
    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton, negButton;
    JPanel panel;

    // Font chữ chung
    Font myFont = new Font("Ink Free", Font.BOLD, 30);

    // Biến lưu trữ giá trị tính toán
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    // Constructor: Nơi thiết kế giao diện
    public Calculator() {

        // Cài đặt khung cửa sổ chính
        frame = new JFrame("Máy tính Java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 550);
        frame.setLayout(null);

        // Cài đặt màn hình hiển thị
        textfield = new JTextField();
        textfield.setBounds(50, 25, 300, 50);
        textfield.setFont(myFont);
        textfield.setEditable(false); // Không cho gõ phím, chỉ bấm nút

        // Khởi tạo các nút chức năng
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("Clr");
        negButton = new JButton("(-)"); // Nút âm (tùy chọn thêm)

        // Đưa vào mảng để cài đặt thuộc tính chung nhanh hơn
        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = negButton;

        for(int i = 0; i < 9; i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
        }

        // Khởi tạo các nút số 0-9
        for(int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
        }

        // Vị trí nút Delete và Clear
        delButton.setBounds(50, 430, 100, 50);
        clrButton.setBounds(160, 430, 100, 50);
        negButton.setBounds(270, 430, 100, 50); // Thêm nút âm bên cạnh

        // Tạo Panel chứa các nút (Lưới 4x4)
        panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        // Thêm nút vào Panel theo thứ tự từ trái qua phải, trên xuống dưới
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
        
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
        
        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(divButton);

        // Thêm các thành phần vào Frame
        frame.add(panel);
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(negButton);
        frame.add(textfield);
        
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        // 1. Xử lý bấm số
        for(int i=0; i<10; i++) {
            if(e.getSource() == numberButtons[i]) {
                // Nếu đang hiển thị "Lỗi", bấm số sẽ reset lại
                if(textfield.getText().equals("Lỗi")) {
                    textfield.setText("");
                }
                textfield.setText(textfield.getText().concat(String.valueOf(i)));
            }
        }
        
        // 2. Xử lý dấu chấm thập phân
        if(e.getSource() == decButton) {
            if(!textfield.getText().contains(".")) {
                textfield.setText(textfield.getText().concat("."));
            }
        }
        
        // 3. Xử lý chọn phép tính
        if(e.getSource() == addButton) {
            setOperator('+');
        }
        if(e.getSource() == subButton) {
            setOperator('-');
        }
        if(e.getSource() == mulButton) {
            setOperator('*');
        }
        if(e.getSource() == divButton) {
            setOperator('/');
        }
        
        // 4. Xử lý nút Bằng (=)
        if(e.getSource() == equButton) {
            // Try-catch đề phòng người dùng bấm = khi chưa nhập gì
            try {
                num2 = Double.parseDouble(textfield.getText());
                
                switch(operator) {
                    case '+':
                        result = num1 + num2;
                        break;
                    case '-':
                        result = num1 - num2;
                        break;
                    case '*':
                        result = num1 * num2;
                        break;
                    case '/':
                        if(num2 == 0) {
                            textfield.setText("Lỗi");
                            return; // Dừng hàm
                        }
                        result = num1 / num2;
                        break;
                }
                
                // Xử lý hiển thị kết quả: Nếu là số nguyên thì bỏ đuôi .0
                if(result % 1 == 0) {
                    textfield.setText(String.valueOf((int)result));
                } else {
                    textfield.setText(String.valueOf(result));
                }
                
                num1 = result; // Lưu kết quả để tính tiếp
            } catch (Exception ex) {
                // Không làm gì nếu lỗi
            }
        }
        
        // 5. Xử lý nút Clear
        if(e.getSource() == clrButton) {
            textfield.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
        }
        
        // 6. Xử lý nút Delete (Xóa 1 ký tự)
        if(e.getSource() == delButton) {
            String string = textfield.getText();
            textfield.setText("");
            for(int i=0; i<string.length()-1; i++) {
                textfield.setText(textfield.getText() + string.charAt(i));
            }
        }
        
        // 7. Xử lý nút Âm (-) (Optional)
        if(e.getSource() == negButton) {
            if(textfield.getText().length() > 0) {
                double temp = Double.parseDouble(textfield.getText());
                temp *= -1;
                 if(temp % 1 == 0) {
                    textfield.setText(String.valueOf((int)temp));
                } else {
                    textfield.setText(String.valueOf(temp));
                }
            }
        }
    }

    // Hàm phụ trợ để set phép tính cho gọn code
    private void setOperator(char op) {
        if(!textfield.getText().equals("") && !textfield.getText().equals("Lỗi")) {
            num1 = Double.parseDouble(textfield.getText());
            operator = op;
            textfield.setText("");
        }
    }
}