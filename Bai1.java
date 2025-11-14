import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import java.util.Scanner; // <--- THÊM IMPORT NÀY

/**
 * Ứng dụng máy tính đơn giản, minh họa 3 cách khác nhau để chọn phép toán.
 * Lớp này triển khai ActionListener để xử lý sự kiện cho tất cả các thành phần.
 * * activeCase = 1: Border + Grid (JButton)
 * activeCase = 2: Border + GridBag (JRadioButton + ButtonGroup)
 * activeCase = 3: Flow (JComboBox)
 */
public class Bai1 extends JFrame implements ActionListener {
    // --- Components chung ---
    private JTextField txtSo1, txtSo2, txtKetQua;
    private JLabel lblSo1, lblSo2, lblKetQua;

    // --- Components riêng cho từng Case ---
    private JButton btnLamMoi, btnThucHien1; // Case 1
    private JRadioButton rbCong, rbTru, rbNhan, rbChia; // Case 2
    private ButtonGroup bgPhepToan;
    private JPanel pnlCase2Control;
    private JComboBox<String> cbPhepToan; // Case 3

    // Phép toán hiện tại (được chọn từ Case 2 hoặc 3)
    private String selectedOperation = "Cộng"; // Default for Case 2 & 3

    // Trường hợp hiển thị, được truyền qua constructor
    private final int activeCase;

    public Bai1(int caseNumber) { // <--- THÊM THAM SỐ ĐỂ NHẬN SỐ TRƯỜNG HỢP TỪ main
        this.activeCase = caseNumber; // Khởi tạo trường hợp

        setTitle("Bài 1: PHÉP TÍNH SỐ HỌC (TH: " + this.activeCase + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Thay đổi kích thước ban đầu để phù hợp với cả 3 case
        setSize(450, 320);
        setLocationRelativeTo(null);

        // 1. Khởi tạo các Component chung
        txtSo1 = new JTextField(10);
        txtSo2 = new JTextField(10);
        txtKetQua = new JTextField(10);
        txtKetQua.setEditable(false);

        lblSo1 = new JLabel("Nhập số thứ nhất:");
        lblSo2 = new JLabel("Nhập số thứ hai:");
        lblKetQua = new JLabel("Kết quả:");

        // Cấu hình Font và Màu sắc
        Font titleFont = new Font("Arial", Font.BOLD, 18);
        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Color blueColor = new Color(0, 0, 150);

        // Đặt Font cho các Label
        lblSo1.setFont(labelFont);
        lblSo2.setFont(labelFont);
        lblKetQua.setFont(labelFont);

        // --- Layout Chính: BorderLayout ---
        setLayout(new BorderLayout(10, 10));

        // --- HEADER (NORTH) ---
        JLabel lblTitle = new JLabel("PHÉP TÍNH SỐ HỌC", SwingConstants.CENTER);
        lblTitle.setFont(titleFont);
        lblTitle.setForeground(blueColor);
        add(lblTitle, BorderLayout.NORTH);

        // --- INPUT/RESULT PANEL (CENTER) ---
        // Sử dụng GridBagLayout để căn chỉnh các ô nhập liệu
        JPanel pnlInputResult = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Dòng 1: Số thứ nhất
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        pnlInputResult.add(lblSo1, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        pnlInputResult.add(txtSo1, gbc);

        // Dòng 2: Số thứ hai
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        pnlInputResult.add(lblSo2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        pnlInputResult.add(txtSo2, gbc);

        // Dòng 3: Kết quả
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        pnlInputResult.add(lblKetQua, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        pnlInputResult.add(txtKetQua, gbc);

        add(pnlInputResult, BorderLayout.CENTER);

        // --- CONTROL PANEL (SOUTH) - Chọn Case hiển thị ---
        JPanel pnlControl = new JPanel();

        switch (activeCase) { // Sử dụng activeCase đã được truyền vào
            case 1:
                pnlControl = createCase1UI();
                // Thay đổi label Kết quả cho Case 1 (theo ảnh)
                lblKetQua.setText("Tổng:");
                break;
            case 2:
                pnlControl = createCase2UI();
                lblKetQua.setText("Kết quả:"); // Trả lại label mặc định cho các Case có nhiều phép toán
                break;
            case 3:
                pnlControl = createCase3UI();
                lblKetQua.setText("Kết quả:"); // Trả lại label mặc định cho các Case có nhiều phép toán
                break;
            default:
                pnlControl.add(new JLabel("Chưa chọn Case hiển thị"));
                break;
        }

        add(pnlControl, BorderLayout.SOUTH);
        pack(); // Tự động điều chỉnh kích thước để vừa với các components
    }

    /**
     * TRƯỜNG HỢP 1: JButton
     * Layout: Border + Grid (dành cho các nút)
     * Interface: ActionListener (cho JButton)
     * Abstract Method: actionPerformed(ActionEvent e)
     */
    private JPanel createCase1UI() {
        // JPanel con sử dụng GridLayout (1 hàng, 2 cột) cho 2 nút
        JPanel pnlButtons = new JPanel(new GridLayout(1, 2, 10, 0));

        btnLamMoi = new JButton("Làm mới");
        btnThucHien1 = new JButton("Tính tổng");

        pnlButtons.add(btnLamMoi);
        pnlButtons.add(btnThucHien1);

        // Đăng ký Listener
        btnLamMoi.addActionListener(this);
        btnThucHien1.addActionListener(this);

        // Panel chứa pnlButtons, sử dụng BorderLayout để cố định vị trí
        JPanel pnlCase1 = new JPanel(new BorderLayout());
        pnlCase1.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));
        pnlCase1.add(pnlButtons, BorderLayout.CENTER);

        return pnlCase1;
    }

    /**
     * TRƯỜNG HỢP 2: JRadioButton + ButtonGroup
     * Layout: Border + GridBag (dành cho các nút radio)
     * Interface: ActionListener (cho JRadioButton)
     * Abstract Method: actionPerformed(ActionEvent e)
     */
    private JPanel createCase2UI() {
        pnlCase2Control = new JPanel(new GridBagLayout());

        rbCong = new JRadioButton("Cộng", true); // Mặc định chọn Cộng
        rbTru = new JRadioButton("Trừ");
        rbNhan = new JRadioButton("Nhân");
        rbChia = new JRadioButton("Chia");

        // Gắn các nút radio vào ButtonGroup (chỉ chọn được 1)
        bgPhepToan = new ButtonGroup();
        bgPhepToan.add(rbCong);
        bgPhepToan.add(rbTru);
        bgPhepToan.add(rbNhan);
        bgPhepToan.add(rbChia);

        // Đăng ký Listener
        rbCong.addActionListener(this);
        rbTru.addActionListener(this);
        rbNhan.addActionListener(this);
        rbChia.addActionListener(this);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);

        // Thêm label "Phép toán:"
        gbc.gridx = 0; gbc.gridy = 0;
        pnlCase2Control.add(new JLabel("Phép toán:"), gbc);

        // Thêm các nút radio
        gbc.gridx = 1; pnlCase2Control.add(rbCong, gbc);
        gbc.gridx = 2; pnlCase2Control.add(rbTru, gbc);
        gbc.gridx = 3; pnlCase2Control.add(rbNhan, gbc);
        gbc.gridx = 4; pnlCase2Control.add(rbChia, gbc);

        // Khi khởi tạo, cập nhật phép toán hiện tại
        updateSelectedOperation(rbCong.getText());

        // Panel chứa pnlCase2Control, sử dụng BorderLayout
        JPanel pnlCase2 = new JPanel(new BorderLayout());
        pnlCase2.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        pnlCase2.add(pnlCase2Control, BorderLayout.CENTER);
        return pnlCase2;
    }

    /**
     * TRƯỜNG HỢP 3: JComboBox
     * Layout: Flow (dành cho JComboBox)
     * Interface: ActionListener (cho JComboBox)
     * Abstract Method: actionPerformed(ActionEvent e)
     */
    private JPanel createCase3UI() {
        // Sử dụng FlowLayout
        JPanel pnlCase3Control = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        String[] ops = {"-Chọn Phép Toán-", "Cộng", "Trừ", "Nhân", "Chia"};
        cbPhepToan = new JComboBox<>(ops);
        cbPhepToan.setFont(new Font("Arial", Font.PLAIN, 14));
        cbPhepToan.setSelectedIndex(1); // Mặc định chọn Cộng

        pnlCase3Control.add(new JLabel("Chọn Phép toán:"));
        pnlCase3Control.add(cbPhepToan);

        // Đăng ký Listener
        cbPhepToan.addActionListener(this);

        // Panel chứa pnlCase3Control, sử dụng BorderLayout
        JPanel pnlCase3 = new JPanel(new BorderLayout());
        pnlCase3.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        pnlCase3.add(pnlCase3Control, BorderLayout.CENTER);
        return pnlCase3;
    }

    // Cập nhật phép toán được chọn (dùng cho Case 2 và 3)
    private void updateSelectedOperation(String op) {
        if (!op.equals("-Chọn Phép Toán-")) {
            this.selectedOperation = op;
        }
    }

    // Phương thức xử lý logic tính toán
    private void calculate() {
        try {
            double num1 = Double.parseDouble(txtSo1.getText());
            double num2 = Double.parseDouble(txtSo2.getText());
            double result = 0;

            String operation = "";

            // Xử lý phép toán dựa trên activeCase
            if (activeCase == 1) {
                // Case 1 chỉ có nút "Tính tổng"
                operation = "Cộng";
            } else if (activeCase == 2 || activeCase == 3) {
                // Case 2 và 3 sử dụng phép toán đã chọn
                operation = this.selectedOperation;
            }

            switch (operation) {
                case "Cộng":
                    result = num1 + num2;
                    break;
                case "Trừ":
                    result = num1 - num2;
                    break;
                case "Nhân":
                    result = num1 * num2;
                    break;
                case "Chia":
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(this, "Lỗi: Không thể chia cho 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    result = num1 / num2;
                    break;
                default:
                    // Bỏ qua tính toán nếu chưa chọn phép toán (áp dụng cho Case 3)
                    if (activeCase == 3 && this.selectedOperation.equals("-Chọn Phép Toán-")) {
                        // Không hiển thị cảnh báo nếu là lựa chọn mặc định
                    } else if (activeCase != 1) {
                        JOptionPane.showMessageDialog(this, "Vui lòng chọn một phép toán.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    }
                    return;
            }

            txtKetQua.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            // Xử lý lỗi khi nhập không phải là số
            JOptionPane.showMessageDialog(this, "Chỉ nhập số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtKetQua.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Có lỗi xảy ra: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtKetQua.setText("");
        }
    }

    // Xử lý sự kiện (Phương thức trừu tượng của ActionListener)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (activeCase == 1) {
            // Xử lý sự kiện cho Case 1 (JButton)
            if (e.getSource() == btnThucHien1) {
                calculate(); // "Tính tổng"
            } else if (e.getSource() == btnLamMoi) {
                clearFields();
            }
        } else {
            // Xử lý sự kiện cho Case 2 & 3
            if (e.getSource() instanceof JRadioButton) {
                // Case 2: Cập nhật phép toán khi nút radio thay đổi
                JRadioButton rb = (JRadioButton) e.getSource();
                if (rb.isSelected()) {
                    updateSelectedOperation(rb.getText());
                    calculate();
                }
            } else if (e.getSource() instanceof JComboBox) {
                // Case 3: Cập nhật phép toán khi mục ComboBox thay đổi
                @SuppressWarnings("unchecked")
                JComboBox<String> cb = (JComboBox<String>) e.getSource();
                updateSelectedOperation((String) cb.getSelectedItem());
                calculate();
            } else if (e.getSource() == btnLamMoi) {
                clearFields();
            }
        }
    }

    // Phương thức làm sạch các ô nhập liệu
    private void clearFields() {
        txtSo1.setText("");
        txtSo2.setText("");
        txtKetQua.setText("");

        if (activeCase == 2) {
            // Chọn lại "Cộng"
            rbCong.setSelected(true);
            updateSelectedOperation("Cộng");
        } else if (activeCase == 3) {
            // Chọn lại "Cộng"
            cbPhepToan.setSelectedIndex(1);
            updateSelectedOperation("Cộng");
        }
    }

    public static void main(String[] args) {
        int caseNumber = 1; // Mặc định là Trường hợp 1
        Scanner scanner = new Scanner(System.in); // <--- TẠO ĐỐI TƯỢNG SCANNER

        System.out.println("----------------------------------------");
        System.out.println("ỨNG DỤNG PHÉP TÍNH SỐ HỌC (Swing GUI)");
        System.out.println("Vui lòng chọn chế độ (Case 1, 2, hoặc 3):");
        System.out.println("  1: Dùng JButton (Tính Tổng)");
        System.out.println("  2: Dùng JRadioButton (4 Phép Toán)");
        System.out.println("  3: Dùng JComboBox (4 Phép Toán)");
        System.out.println("----------------------------------------");

        boolean validInput = false;
        while (!validInput) {
            System.out.print("Nhập số Case (1, 2, hoặc 3): ");
            // Kiểm tra xem đầu vào tiếp theo có phải là số nguyên không
            if (scanner.hasNextInt()) {
                int inputCase = scanner.nextInt();
                // Kiểm tra tính hợp lệ của số Case
                if (inputCase >= 1 && inputCase <= 3) {
                    caseNumber = inputCase;
                    validInput = true;
                } else {
                    System.out.println("Lỗi: Vui lòng nhập số 1, 2, hoặc 3.");
                }
            } else {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập số.");
                scanner.next(); // Bỏ qua đầu vào không hợp lệ để tránh vòng lặp vô hạn
            }
        }

        scanner.close(); // Đóng Scanner khi đã đọc xong

        final int finalCaseNumber = caseNumber;

        SwingUtilities.invokeLater(() -> {
            new Bai1(finalCaseNumber).setVisible(true); // <--- TRUYỀN THAM SỐ VÀO CONSTRUCTOR
        });
    }
}