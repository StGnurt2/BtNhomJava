import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Bài 4: Ứng dụng Quản lý Thư viện sử dụng JTabbedPane
 * Chỉ làm giao diện, chưa xử lý logic.
 */
public class Bai4 extends JFrame {

    private JTabbedPane tabbedPane;

    public Bai4() {
        setTitle("Quản lý mượn sách thư viện");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        // Khởi tạo JTabbedPane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        // Thêm các tab
        tabbedPane.addTab("Quản lý sách", createBookManagementTab());
        tabbedPane.addTab("Quản lý bạn đọc", createReaderManagementTab());
        tabbedPane.addTab("Quản lý mượn sách", createLoanManagementTab());

        add(tabbedPane);
    }

    // --- Phương thức tạo Tab Quản lý Sách ---
    private JPanel createBookManagementTab() {
        // Sử dụng BorderLayout cho cả Panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 1. Phần Bảng (CENTER)
        String[] bookColumns = {"Mã Sách", "Tên sách", "Tác giả", "Chuyên mục", "Năm xuất bản", "Số lượng"};
        JTable bookTable = new JTable(new Object[15][bookColumns.length], bookColumns);
        bookTable.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        // 2. Phần Nút Chức Năng (SOUTH)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 10));
        buttonPanel.add(createStyledButton("Thêm mới"));
        buttonPanel.add(createStyledButton("Sửa"));
        buttonPanel.add(createStyledButton("Xóa"));

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // --- Phương thức tạo Tab Quản lý Bạn Đọc ---
    private JPanel createReaderManagementTab() {
        // Sử dụng BorderLayout cho cả Panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 1. Phần Bảng (CENTER)
        String[] readerColumns = {"Mã bạn đọc", "Họ tên", "Địa chỉ", "Số điện thoại"};
        JTable readerTable = new JTable(new Object[15][readerColumns.length], readerColumns);
        readerTable.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(readerTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        // 2. Phần Nút Chức Năng (SOUTH)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 10));
        buttonPanel.add(createStyledButton("Thêm mới"));
        buttonPanel.add(createStyledButton("Sửa"));
        buttonPanel.add(createStyledButton("Xóa"));

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // --- Phương thức tạo Tab Quản lý Mượn Sách ---
    private JPanel createLoanManagementTab() {
        // Sử dụng BorderLayout cho cả Panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 1. Phần Bảng (CENTER)
        String[] loanColumns = {"Mã SV", "Họ tên", "Mã sách", "Tên sách", "Số lượng"};
        JTable loanTable = new JTable(new Object[15][loanColumns.length], loanColumns);
        loanTable.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(loanTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        // 2. Phần Nút Chức Năng (SOUTH)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 10));
        buttonPanel.add(createStyledButton("Thêm mới"));
        buttonPanel.add(createStyledButton("Sửa"));
        buttonPanel.add(createStyledButton("Xóa"));

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // Phương thức tạo nút có kiểu dáng đồng nhất
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setPreferredSize(new Dimension(120, 35));
        return button;
    }


    public static void main(String[] args) {
        // Đảm bảo giao diện được tạo trên Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new Bai4().setVisible(true));
    }
}