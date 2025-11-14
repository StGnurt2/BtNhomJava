import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.awt.font.TextAttribute;
import java.util.Hashtable;

/**
 * Bài 3: Ứng dụng đọc file text, hiển thị nội dung
 * và sử dụng MenuBar để định dạng Font và Color.
 */
public class Bai3 extends JFrame implements ActionListener {

    // --- Components Giao diện Chính ---
    private JMenuBar menuBar;
    private JMenu menuFormat, menuExit;
    private JMenuItem miFont, miColor, miExit;

    private JTextField txtFilePath;
    private JButton btnBrowse, btnDisplayContent;
    private JTextArea txtContent;

    // --- Components Dialog ---
    private FontDialog fontDialog;

    public Bai3() {
        setTitle("Bài 3: Trình xem File Text và Định dạng");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Khởi tạo và Thiết lập Menu Bar
        setupMenuBar();

        // 2. Thiết lập Panel Nhập File Path (NORTH)
        JPanel pnlFile = setupFilePanel();

        // 3. Thiết lập Content Panel (CENTER)
        JPanel pnlContent = setupContentPanel();

        // Thêm các Panel vào JFrame
        add(pnlFile, BorderLayout.NORTH);
        add(pnlContent, BorderLayout.CENTER);

        // Thiết lập padding xung quanh Frame
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // Khởi tạo Dialog
        fontDialog = new FontDialog(this, "Chọn Font chữ");
    }

    // --- Thiết lập Menu Bar ---
    private void setupMenuBar() {
        menuBar = new JMenuBar();

        // Menu Format
        menuFormat = new JMenu("Format");
        miFont = new JMenuItem("Font");
        miColor = new JMenuItem("Color");

        miFont.addActionListener(this);
        miColor.addActionListener(this);

        menuFormat.add(miFont);
        menuFormat.add(miColor);

        // Menu Exit
        menuExit = new JMenu("Exit");
        miExit = new JMenuItem("Exit Application");
        miExit.addActionListener(this);

        menuExit.add(miExit);

        menuBar.add(menuFormat);
        menuBar.add(menuExit);

        setJMenuBar(menuBar);
    }

    // --- Thiết lập Panel Nhập File Path (NORTH) ---
    private JPanel setupFilePanel() {
        JPanel pnl = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Label File:
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        pnl.add(new JLabel("File:"), gbc);

        // Text Field Path:
        txtFilePath = new JTextField(30);
        txtFilePath.setEditable(false);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        pnl.add(txtFilePath, gbc);

        // Button Browse:
        btnBrowse = new JButton("Browse");
        btnBrowse.addActionListener(this);
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        pnl.add(btnBrowse, gbc);

        // Label Nội dung:
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        pnl.add(new JLabel("Nội dung:"), gbc);

        // Button Hiển thị nội dung
        btnDisplayContent = new JButton("Hiển thị nội dung");
        btnDisplayContent.addActionListener(this);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        pnl.add(btnDisplayContent, gbc);

        return pnl;
    }

    // --- Thiết lập Content Panel (CENTER) ---
    private JPanel setupContentPanel() {
        JPanel pnl = new JPanel(new BorderLayout());

        txtContent = new JTextArea();
        txtContent.setLineWrap(true);
        txtContent.setWrapStyleWord(true);
        txtContent.setFont(new Font("Arial", Font.PLAIN, 14)); // Font mặc định

        JScrollPane scrollPane = new JScrollPane(txtContent);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        pnl.add(scrollPane, BorderLayout.CENTER);
        return pnl;
    }

    // --- Phương thức Xử lý Event ---

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBrowse) {
            chooseFile();
        } else if (e.getSource() == btnDisplayContent) {
            readAndDisplayContent();
        } else if (e.getSource() == miFont) {
            showFontDialog();
        } else if (e.getSource() == miColor) {
            showColorChooser();
        } else if (e.getSource() == miExit) {
            System.exit(0);
        }
    }

    // --- Chức năng File ---
    private void chooseFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            txtFilePath.setText(selectedFile.getAbsolutePath());
        }
    }

    private void readAndDisplayContent() {
        String filePath = txtFilePath.getText();
        if (filePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn file trước.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            txtContent.setText(content);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi đọc file: " + ex.getMessage(), "Lỗi I/O", JOptionPane.ERROR_MESSAGE);
            txtContent.setText("Không thể đọc nội dung file.");
        }
    }

    // --- Chức năng Định dạng ---

    private void showFontDialog() {
        // Đặt font hiện tại của JTextArea cho dialog
        fontDialog.setCurrentFont(txtContent.getFont());
        fontDialog.setVisible(true);
    }

    // Phương thức callback từ FontDialog để áp dụng Font mới
    public void applyNewFont(Font newFont) {
        if (newFont != null) {
            txtContent.setFont(newFont);
        }
    }

    private void showColorChooser() {
        Color initialColor = txtContent.getForeground();
        Color selectedColor = JColorChooser.showDialog(
                this,
                "Chọn Màu chữ",
                initialColor);

        if (selectedColor != null) {
            txtContent.setForeground(selectedColor);
        }
    }


    // --- Lớp JDialog cho việc Chọn Font (Tái sử dụng logic từ Bài 2) ---

    class FontDialog extends JDialog implements ActionListener {
        // Tham chiếu đến JFrame cha (Bai3)
        private Bai3 parentFrame;

        // Components cho Font Name
        private JComboBox<String> cbFontName;
        private String[] fontNames = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();

        // Components cho Font Style
        private JCheckBox cbBold, cbItalic, cbUnderline;

        // Components cho Font Size
        private JComboBox<Integer> cbFontSize;
        private Integer[] fontSizes = {8, 10, 12, 14, 16, 18, 20, 24, 28, 32, 36, 48, 72};

        private JButton btnApply;

        public FontDialog(Bai3 parent, String title) {
            super(parent, title, true);
            this.parentFrame = parent;
            setLayout(new BorderLayout());
            setSize(350, 300);
            setLocationRelativeTo(parent);

            initComponents();

            JPanel pnlControls = createControlsPanel();
            add(pnlControls, BorderLayout.CENTER);

            JPanel pnlButton = new JPanel(new FlowLayout(FlowLayout.CENTER));
            btnApply = new JButton("Đặt Font");
            btnApply.addActionListener(this);
            pnlButton.add(btnApply);
            add(pnlButton, BorderLayout.SOUTH);

            pack();
        }

        public void setCurrentFont(Font font) {
            // Lấy font name và size
            cbFontName.setSelectedItem(font.getName());
            cbFontSize.setSelectedItem(font.getSize());

            // Đặt kiểu chữ (Bold/Italic)
            cbBold.setSelected(font.isBold());
            cbItalic.setSelected(font.isItalic());

            // Kiểm tra thuộc tính gạch chân (underline)
            boolean isUnderlined = false;
            if (font.getAttributes().containsKey(TextAttribute.UNDERLINE) &&
                    font.getAttributes().get(TextAttribute.UNDERLINE).equals(TextAttribute.UNDERLINE_ON)) {
                isUnderlined = true;
            }
            cbUnderline.setSelected(isUnderlined);
        }

        private void initComponents() {
            // Font Name
            cbFontName = new JComboBox<>(fontNames);
            cbFontName.setEditable(false);

            // Font Style
            cbBold = new JCheckBox("Bold");
            cbItalic = new JCheckBox("Italic");
            cbUnderline = new JCheckBox("Underline");

            // Font Size
            cbFontSize = new JComboBox<>(fontSizes);
        }

        private JPanel createControlsPanel() {
            JPanel pnl = new JPanel(new GridBagLayout());
            pnl.setBorder(new EmptyBorder(15, 15, 15, 15));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(8, 5, 8, 5);
            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // --- Row 1: Font Name ---
            gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
            pnl.add(new JLabel("Tên Font:"), gbc);
            gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2; gbc.weightx = 1.0;
            pnl.add(cbFontName, gbc);

            // --- Row 2: Font Style ---
            gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0;
            pnl.add(new JLabel("Kiểu chữ:"), gbc);

            JPanel pnlStyles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            pnlStyles.add(cbBold);
            pnlStyles.add(cbItalic);
            pnlStyles.add(cbUnderline);

            gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; gbc.weightx = 1.0;
            pnl.add(pnlStyles, gbc);

            // --- Row 3: Font Size ---
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; gbc.weightx = 0;
            pnl.add(new JLabel("Cỡ chữ:"), gbc);
            gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 1; gbc.weightx = 0.5;
            pnl.add(cbFontSize, gbc);

            return pnl;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnApply) {
                String fontName = (String) cbFontName.getSelectedItem();
                Integer fontSize = (Integer) cbFontSize.getSelectedItem();

                // 1. Tính toán Font Style (Bold/Italic)
                int fontStyle = Font.PLAIN;
                if (cbBold.isSelected()) {
                    fontStyle |= Font.BOLD;
                }
                if (cbItalic.isSelected()) {
                    fontStyle |= Font.ITALIC;
                }

                // 2. Tạo Font cơ bản (chưa có gạch chân)
                Font baseFont = new Font(fontName, fontStyle, fontSize);
                Font finalFont = baseFont;

                // 3. Xử lý gạch chân (Underline)
                if (cbUnderline.isSelected()) {
                    Hashtable<TextAttribute, Object> attributes = new Hashtable<>();
                    attributes.putAll(baseFont.getAttributes());
                    attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);

                    finalFont = Font.getFont(attributes);
                }

                // GỬI DỮ LIỆU SANG JFrame CHÍNH
                parentFrame.applyNewFont(finalFont);

                // Đóng JDialog
                dispose();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai3().setVisible(true));
    }
}