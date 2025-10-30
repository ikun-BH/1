import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class MotivationalPopup {
    private static final String[] MESSAGES = {
            "坚持就是胜利！",
            "每一天都是新的开始！",
            "努力不会辜负你！",
            "相信自己，你能行！",
            "成功源于不懈的努力！",
            "越努力，越幸运！",
            "梦想还是要有的，万一实现了呢！",
            "不要轻易放弃，阳光总在风雨后！",
            "今天的努力，明天的实力！",
            "行动是成功的阶梯！"
    };

    private static Random random = new Random();
    private static int windowCounter = 0;

    public static void main(String[] args) {
        // 确保GUI创建在事件分发线程中
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        // 创建定时器，每100毫秒弹出一个新窗口
        Timer timer = new Timer(100, e -> createPopupWindow());
        timer.start();

        // 添加关闭程序的钩子
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("程序已停止");
        }));

        System.out.println("程序已启动，按Ctrl+C停止");
    }

    private static void createPopupWindow() {
        // 创建窗口，标题设为"温馨提示"
        JFrame frame = new JFrame("温馨提示");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 设置窗口外观为系统默认，确保有标题栏
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 获取屏幕尺寸
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // 随机设置窗口大小和位置
        int width = random.nextInt(201) + 300;  // 300-500（更宽）
        int height = random.nextInt(101) + 150; // 150-250
        int x = random.nextInt(Math.max(1, screenWidth - width));
        int y = random.nextInt(Math.max(1, screenHeight - height));

        frame.setBounds(x, y, width, height);

        // 生成浅色调背景颜色
        Color bgColor = generateLightColor();

        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 黑色边框

        // 创建内容标签（黑色文字，居中对齐）
        JLabel contentLabel = new JLabel(getRandomMessage(), JLabel.CENTER);
        contentLabel.setForeground(Color.BLACK);
        contentLabel.setFont(new Font("SimSun", Font.BOLD, 16));

        mainPanel.add(contentLabel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private static String getRandomMessage() {
        return MESSAGES[random.nextInt(MESSAGES.length)];
    }

    private static Color generateLightColor() {
        // 生成浅色调颜色（RGB值在180-255之间）
        int r = 180 + random.nextInt(76);  // 180-255
        int g = 180 + random.nextInt(76);  // 180-255
        int b = 180 + random.nextInt(76);  // 180-255

        return new Color(r, g, b);
    }
}