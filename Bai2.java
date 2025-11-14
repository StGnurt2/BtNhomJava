import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Hashtable;
// THÊM DÒNG IMPORT NÀY ĐỂ SỬ DỤNG TextAttribute CHO GẠCH CHÂN
import java.awt.font.TextAttribute;

/**
 * Lớp chính của ứng dụng (JFrame)
 * Hiển thị dòng chữ "Tôi yêu PTIT" và nút mở JDialog để chọn font.
 */
class Bai2 extends JFrame implements ActionListener {
    private JLabel lblText;
    private JButton btnSetFont;
    private Font currentFont; // Font hiện tại để áp dụng cho lblText

    // Lưu trữ tham chiếu đến JDialog để mở và lấy kết quả
    private FontDialog fontDialog;

    public Bai2() {
        setTitle("Bài 2: Đặt Font chữ (JFrame)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Khởi tạo Label
        currentFont = new Font("Arial", Font.BOLD, 24); // Font mặc định
        lblText = new JLabel("Tôi yêu PTIT", SwingConstants.CENTER);
        lblText.setFont(currentFont);
        lblText.setForeground(new Color(0, 0, 150)); // Màu xanh đậm
        lblText.setBorder(new EmptyBorder(30, 10, 10, 10));

        // 2. Khởi tạo Button
        btnSetFont = new JButton("Đặt Font");
        btnSetFont.addActionListener(this);

        // Panel cho Button
        JPanel pnlButton = new JPanel();
        pnlButton.setBorder(new EmptyBorder(10, 10, 20, 10));
        pnlButton.add(btnSetFont);

        // Thêm components vào JFrame
        add(lblText, BorderLayout.CENTER);
        add(pnlButton, BorderLayout.SOUTH);

        // Khởi tạo JDialog (truyền JFrame cha là this)
        fontDialog = new FontDialog(this, "Chọn Font chữ");
    }

    /**
     * Phương thức được gọi khi JDialog trả về kết quả Font mới.
     * @param newFont Font mới được chọn từ JDialog.
     */
    public void applyNewFont(Font newFont) {
        if (newFont != null) {
            this.currentFont = newFont;
            // Dùng setFont()
            lblText.setFont(this.currentFont);

            // Xử lý riêng cho gạch chân (vì Font.getFont(attributes) trả về Font có thuộc tính)
            // Nếu newFont có thuộc tính TextAttribute, JLabels sẽ tự động dùng nó
            // Nếu không, chúng ta có thể cần đặt lại thuộc tính nếu cần.
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSetFont) {
            // Đặt lại font hiện tại cho dialog trước khi hiển thị
            fontDialog.setCurrentFont(currentFont);

            // Hiển thị JDialog (mode: BLOCKING)
            fontDialog.setVisible(true);

            // Dữ liệu sẽ được nhận thông qua phương thức applyNewFont()
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai2().setVisible(true));
    }
}

/**
 * Lớp JDialog để lựa chọn Font (Tên, Kiểu, Cỡ).
 */
class FontDialog extends JDialog implements ActionListener {
    private Bai2 parentFrame; // Tham chiếu đến JFrame cha để gửi dữ liệu về

    // Components cho Font Name
    private JLabel lblFontName;
    private JComboBox<String> cbFontName;
    private String[] fontNames = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();

    // Components cho Font Style
    private JLabel lblFontStyle;
    private JCheckBox cbBold, cbItalic, cbUnderline;

    // Components cho Font Size
    private JLabel lblFontSize;
    private JComboBox<Integer> cbFontSize;
    private Integer[] fontSizes = {8, 10, 12, 14, 16, 18, 20, 24, 28, 32, 36, 48, 72};

    private JButton btnApply;

    // Lưu trữ Font hiện tại của Label chính để khởi tạo JDialog
    private Font initialFont;

    public FontDialog(Bai2 parent, String title) {
        super(parent, title, true); // true: modal (chặn tương tác với cửa sổ cha)
        this.parentFrame = parent;
        setLayout(new BorderLayout());
        setSize(350, 300);
        setLocationRelativeTo(parent);

        // Khởi tạo các Component
        initComponents();

        // Layout cho các phần tử điều khiển (CENTER)
        JPanel pnlControls = createControlsPanel();
        add(pnlControls, BorderLayout.CENTER);

        // Layout cho nút "Đặt Font" (SOUTH)
        JPanel pnlButton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnApply = new JButton("Đặt Font");
        btnApply.addActionListener(this);
        pnlButton.add(btnApply);
        add(pnlButton, BorderLayout.SOUTH);

        pack(); // Điều chỉnh kích thước
    }

    // Thiết lập Font ban đầu từ JFrame cha
    public void setCurrentFont(Font font) {
        this.initialFont = font;

        // Lấy font name và size từ font hiện tại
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
        lblFontName = new JLabel("Tên Font:");
        cbFontName = new JComboBox<>(fontNames);
        cbFontName.setEditable(false);
        cbFontName.setSelectedItem("Arial"); // Mặc định

        // Font Style
        lblFontStyle = new JLabel("Kiểu chữ:");
        cbBold = new JCheckBox("Bold");
        cbItalic = new JCheckBox("Italic");
        cbUnderline = new JCheckBox("Underline");

        // Font Size
        lblFontSize = new JLabel("Cỡ chữ:");
        cbFontSize = new JComboBox<>(fontSizes);
        cbFontSize.setSelectedItem(24); // Mặc định
    }

    private JPanel createControlsPanel() {
        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Row 1: Font Name ---
        gbc.gridx = 0; gbc.gridy = 0;
        pnl.add(lblFontName, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2; gbc.weightx = 1.0;
        pnl.add(cbFontName, gbc);

        // --- Row 2: Font Style ---
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0;
        pnl.add(lblFontStyle, gbc);

        // Panel chứa các CheckBox
        JPanel pnlStyles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlStyles.add(cbBold);
        pnlStyles.add(cbItalic);
        pnlStyles.add(cbUnderline);

        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; gbc.weightx = 1.0;
        pnl.add(pnlStyles, gbc);

        // --- Row 3: Font Size ---
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; gbc.weightx = 0;
        pnl.add(lblFontSize, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 1; gbc.weightx = 0.5;
        pnl.add(cbFontSize, gbc);

        return pnl;
    }

    /**
     * Xử lý khi nhấn nút "Đặt Font".
     */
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
                // Tạo Hashtable chứa thuộc tính gạch chân
                Hashtable<TextAttribute, Object> attributes = new Hashtable<>();
                // Lấy các thuộc tính cơ bản của Font vừa tạo
                attributes.putAll(baseFont.getAttributes());
                // Thêm thuộc tính gạch chân
                attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);

                // Tạo Font mới từ Hashtable
                finalFont = Font.getFont(attributes);
            }

            // GỬI DỮ LIỆU SANG JFrame CHÍNH
            parentFrame.applyNewFont(finalFont);

            // Đóng JDialog
            dispose();
        }
    }
}