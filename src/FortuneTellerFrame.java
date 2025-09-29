import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {
    private JTextArea fortuneArea;
    private ArrayList<String> fortunes;
    private int lastFortuneIndex = -1;
    private Random rand;

    public FortuneTellerFrame() {
        super("Fortune Teller");
        rand = new Random();

        // -------- Top Panel (NORTH) --------
        JPanel topPanel = new JPanel(new BorderLayout());

        ImageIcon icon = new ImageIcon(getClass().getResource("/FortuneTellerIcon.png"));
        JLabel titleLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER); // text centered relative to icon
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);   // text below icon
        titleLabel.setFont(new Font("Serif", Font.BOLD, 36));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);   // center the whole label in the panel

        topPanel.add(titleLabel, BorderLayout.CENTER);

        // -------- Middle Panel (CENTER) --------
        JPanel middlePanel = new JPanel(new BorderLayout());
        fortuneArea = new JTextArea(10, 40);
        fortuneArea.setEditable(false);
        fortuneArea.setFont(new Font("Monospaced", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(fortuneArea);
        middlePanel.add(scrollPane, BorderLayout.CENTER);

        // -------- Bottom Panel (SOUTH) --------
        JPanel bottomPanel = new JPanel(new FlowLayout());

        JButton fortuneButton = new JButton("Read My Fortune!");
        fortuneButton.setFont(new Font("SansSerif", Font.BOLD, 18));

        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 18));

        bottomPanel.add(fortuneButton);
        bottomPanel.add(quitButton);

        // -------- Add Panels to Frame --------
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(middlePanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // -------- Fortune List --------
        fortunes = new ArrayList<>();
        fortunes.add("You will find a magical rune that will immediately kill you when you touch it.");
        fortunes.add("Your ability to detect cats through walls will increase greatly.");
        fortunes.add("Beware of rats plotting against you.");
        fortunes.add("Tomorrow, you will finally watch War of the Worlds.");
        fortunes.add("You will win an argument against Albert Einstein's stored brain.");
        fortunes.add("A crow will remember you.");
        fortunes.add("You will soon suffer the consequences of laughing at someone falling down the stairs.");
        fortunes.add("You will be able to fly for the rest of your life.");
        fortunes.add("You will trip over a small rock and then faceplant into 100 dollars.");
        fortunes.add("Someone will steal your laser pointer you use to play with cats.");
        fortunes.add("Your car will break down just as you got paid for the month.");
        fortunes.add("The vending machine will give you two items instead of just one.");

        // -------- Button Actions (with Lambdas) --------
        fortuneButton.addActionListener(e -> showNewFortune());
        quitButton.addActionListener(e -> System.exit(0));

        // -------- Frame Settings --------
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        setSize(screenWidth * 3 / 4, screenHeight * 3 / 4);
        setLocationRelativeTo(null); // center
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void showNewFortune() {
        int index;
        do {
            index = rand.nextInt(fortunes.size());
        } while (index == lastFortuneIndex);

        String fortune = fortunes.get(index);
        fortuneArea.append(fortune + "\n");
        lastFortuneIndex = index;
    }
}
