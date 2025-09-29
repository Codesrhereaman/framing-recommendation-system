package package_creation.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.List;

// Main Application Class
public class FarmingRecommendationSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FarmingGUI().setVisible(true);
        });
    }
}

// Crop Data Model
class Crop {
    String name;
    int growthDays;
    Map<String, ActivitySchedule> activities;
    String season;
    String soilType;

    public Crop(String name, int growthDays, String season, String soilType) {
        this.name = name;
        this.growthDays = growthDays;
        this.season = season;
        this.soilType = soilType;
        this.activities = new HashMap<>();
    }

    public void addActivity(String activityName, ActivitySchedule schedule) {
        activities.put(activityName, schedule);
    }
}

// Activity Schedule Model
class ActivitySchedule {
    String activityName;
    List<Integer> dayRanges; // Days after planting
    String frequency;
    String description;
    String priority;

    public ActivitySchedule(String activityName, String description, String priority) {
        this.activityName = activityName;
        this.description = description;
        this.priority = priority;
        this.dayRanges = new ArrayList<>();
    }

    public void addDayRange(int start, int end) {
        for (int i = start; i <= end; i++) {
            dayRanges.add(i);
        }
    }

    public void addSpecificDay(int day) {
        dayRanges.add(day);
    }
}

// User's Planting Record
class PlantingRecord {
    String cropName;
    LocalDate plantingDate;
    String location;
    double area;

    public PlantingRecord(String cropName, LocalDate plantingDate, String location, double area) {
        this.cropName = cropName;
        this.plantingDate = plantingDate;
        this.location = location;
        this.area = area;
    }

    public long getDaysSincePlanting() {
        return ChronoUnit.DAYS.between(plantingDate, LocalDate.now());
    }
}

// Crop Database
class CropDatabase {
    private Map<String, Crop> crops;

    public CropDatabase() {
        crops = new HashMap<>();
        initializeCrops();
    }

    private void initializeCrops() {
        // WHEAT
        Crop wheat = new Crop("Wheat", 120, "Winter", "Loamy");

        ActivitySchedule wheatWatering = new ActivitySchedule("Watering",
                "Irrigate the field thoroughly", "HIGH");
        wheatWatering.addDayRange(1, 5);
        wheatWatering.addDayRange(20, 25);
        wheatWatering.addDayRange(50, 55);
        wheatWatering.addDayRange(80, 85);

        ActivitySchedule wheatFertilizer = new ActivitySchedule("Fertilizer Application",
                "Apply NPK fertilizer (120:60:40 kg/ha)", "HIGH");
        wheatFertilizer.addSpecificDay(21);
        wheatFertilizer.addSpecificDay(45);
        wheatFertilizer.addSpecificDay(75);

        ActivitySchedule wheatPesticide = new ActivitySchedule("Pesticide Spray",
                "Apply pesticide for aphids and rust", "MEDIUM");
        wheatPesticide.addDayRange(30, 35);
        wheatPesticide.addDayRange(60, 65);

        ActivitySchedule wheatWeeding = new ActivitySchedule("Weeding",
                "Remove weeds manually or use herbicide", "MEDIUM");
        wheatWeeding.addDayRange(25, 30);
        wheatWeeding.addDayRange(50, 55);

        ActivitySchedule wheatHarvesting = new ActivitySchedule("Harvesting",
                "Crop is ready for harvest!", "CRITICAL");
        wheatHarvesting.addDayRange(115, 120);

        wheat.addActivity("Watering", wheatWatering);
        wheat.addActivity("Fertilizer", wheatFertilizer);
        wheat.addActivity("Pesticide", wheatPesticide);
        wheat.addActivity("Weeding", wheatWeeding);
        wheat.addActivity("Harvesting", wheatHarvesting);

        // RICE
        Crop rice = new Crop("Rice", 105, "Monsoon", "Clay");

        ActivitySchedule riceWatering = new ActivitySchedule("Watering",
                "Maintain 2-3 inches water level", "CRITICAL");
        riceWatering.addDayRange(1, 105);

        ActivitySchedule riceFertilizer = new ActivitySchedule("Fertilizer Application",
                "Apply urea and DAP", "HIGH");
        riceFertilizer.addSpecificDay(15);
        riceFertilizer.addSpecificDay(35);
        riceFertilizer.addSpecificDay(55);

        ActivitySchedule ricePesticide = new ActivitySchedule("Pesticide Spray",
                "Apply pesticide for stem borer and leaf folder", "HIGH");
        ricePesticide.addDayRange(25, 30);
        ricePesticide.addDayRange(50, 55);
        ricePesticide.addDayRange(70, 75);

        ActivitySchedule riceWeeding = new ActivitySchedule("Weeding",
                "Remove weeds, especially in first 40 days", "HIGH");
        riceWeeding.addDayRange(20, 25);
        riceWeeding.addDayRange(40, 45);

        ActivitySchedule riceHarvesting = new ActivitySchedule("Harvesting",
                "Crop is ready for harvest!", "CRITICAL");
        riceHarvesting.addDayRange(100, 105);

        rice.addActivity("Watering", riceWatering);
        rice.addActivity("Fertilizer", riceFertilizer);
        rice.addActivity("Pesticide", ricePesticide);
        rice.addActivity("Weeding", riceWeeding);
        rice.addActivity("Harvesting", riceHarvesting);

        // CORN (MAIZE)
        Crop corn = new Crop("Corn", 90, "Summer", "Loamy");

        ActivitySchedule cornWatering = new ActivitySchedule("Watering",
                "Water regularly, especially during tasseling", "HIGH");
        cornWatering.addDayRange(1, 7);
        cornWatering.addDayRange(25, 30);
        cornWatering.addDayRange(45, 55);
        cornWatering.addDayRange(70, 75);

        ActivitySchedule cornFertilizer = new ActivitySchedule("Fertilizer Application",
                "Apply nitrogen-rich fertilizer", "HIGH");
        cornFertilizer.addSpecificDay(20);
        cornFertilizer.addSpecificDay(40);

        ActivitySchedule cornPesticide = new ActivitySchedule("Pesticide Spray",
                "Apply pesticide for corn borer and armyworm", "MEDIUM");
        cornPesticide.addDayRange(30, 35);
        cornPesticide.addDayRange(55, 60);

        ActivitySchedule cornWeeding = new ActivitySchedule("Weeding",
                "Keep field weed-free", "MEDIUM");
        cornWeeding.addDayRange(20, 25);
        cornWeeding.addDayRange(40, 45);

        ActivitySchedule cornHarvesting = new ActivitySchedule("Harvesting",
                "Corn is ready for harvest!", "CRITICAL");
        cornHarvesting.addDayRange(85, 90);

        corn.addActivity("Watering", cornWatering);
        corn.addActivity("Fertilizer", cornFertilizer);
        corn.addActivity("Pesticide", cornPesticide);
        corn.addActivity("Weeding", cornWeeding);
        corn.addActivity("Harvesting", cornHarvesting);

        // TOMATO
        Crop tomato = new Crop("Tomato", 75, "All Season", "Sandy Loam");

        ActivitySchedule tomatoWatering = new ActivitySchedule("Watering",
                "Water daily, avoid waterlogging", "HIGH");
        tomatoWatering.addDayRange(1, 75);

        ActivitySchedule tomatoFertilizer = new ActivitySchedule("Fertilizer Application",
                "Apply balanced NPK fertilizer", "HIGH");
        tomatoFertilizer.addSpecificDay(15);
        tomatoFertilizer.addSpecificDay(30);
        tomatoFertilizer.addSpecificDay(45);

        ActivitySchedule tomatoPesticide = new ActivitySchedule("Pesticide Spray",
                "Apply fungicide and insecticide", "HIGH");
        tomatoPesticide.addDayRange(20, 22);
        tomatoPesticide.addDayRange(35, 37);
        tomatoPesticide.addDayRange(50, 52);

        ActivitySchedule tomatoStaking = new ActivitySchedule("Staking & Pruning",
                "Provide support and remove side shoots", "MEDIUM");
        tomatoStaking.addDayRange(25, 30);
        tomatoStaking.addDayRange(40, 45);

        ActivitySchedule tomatoHarvesting = new ActivitySchedule("Harvesting",
                "Tomatoes are ready for harvest!", "CRITICAL");
        tomatoHarvesting.addDayRange(70, 75);

        tomato.addActivity("Watering", tomatoWatering);
        tomato.addActivity("Fertilizer", tomatoFertilizer);
        tomato.addActivity("Pesticide", tomatoPesticide);
        tomato.addActivity("Staking", tomatoStaking);
        tomato.addActivity("Harvesting", tomatoHarvesting);

        // POTATO
        Crop potato = new Crop("Potato", 90, "Winter", "Sandy Loam");

        ActivitySchedule potatoWatering = new ActivitySchedule("Watering",
                "Maintain consistent moisture", "HIGH");
        potatoWatering.addDayRange(1, 5);
        potatoWatering.addDayRange(20, 25);
        potatoWatering.addDayRange(45, 50);
        potatoWatering.addDayRange(70, 72);

        ActivitySchedule potatoFertilizer = new ActivitySchedule("Fertilizer Application",
                "Apply potassium-rich fertilizer", "HIGH");
        potatoFertilizer.addSpecificDay(10);
        potatoFertilizer.addSpecificDay(35);

        ActivitySchedule potatoPesticide = new ActivitySchedule("Pesticide Spray",
                "Apply fungicide for late blight", "HIGH");
        potatoPesticide.addDayRange(30, 35);
        potatoPesticide.addDayRange(55, 60);

        ActivitySchedule potatoEarthing = new ActivitySchedule("Earthing Up",
                "Cover the base with soil", "MEDIUM");
        potatoEarthing.addDayRange(25, 30);
        potatoEarthing.addDayRange(45, 50);

        ActivitySchedule potatoHarvesting = new ActivitySchedule("Harvesting",
                "Potatoes are ready for harvest!", "CRITICAL");
        potatoHarvesting.addDayRange(85, 90);

        potato.addActivity("Watering", potatoWatering);
        potato.addActivity("Fertilizer", potatoFertilizer);
        potato.addActivity("Pesticide", potatoPesticide);
        potato.addActivity("Earthing", potatoEarthing);
        potato.addActivity("Harvesting", potatoHarvesting);

        crops.put("Wheat", wheat);
        crops.put("Rice", rice);
        crops.put("Corn", corn);
        crops.put("Tomato", tomato);
        crops.put("Potato", potato);
    }

    public Crop getCrop(String name) {
        return crops.get(name);
    }

    public Set<String> getAllCropNames() {
        return crops.keySet();
    }
}

// Recommendation Engine
class RecommendationEngine {
    private CropDatabase database;

    public RecommendationEngine(CropDatabase database) {
        this.database = database;
    }

    public List<Recommendation> getRecommendations(PlantingRecord record) {
        List<Recommendation> recommendations = new ArrayList<>();
        Crop crop = database.getCrop(record.cropName);

        if (crop == null) return recommendations;

        long daysSincePlanting = record.getDaysSincePlanting();

        for (ActivitySchedule activity : crop.activities.values()) {
            if (activity.dayRanges.contains((int) daysSincePlanting)) {
                recommendations.add(new Recommendation(
                        activity.activityName,
                        activity.description,
                        activity.priority,
                        (int) daysSincePlanting,
                        "NOW"
                ));
            } else {
                // Find upcoming activities
                for (int day : activity.dayRanges) {
                    if (day > daysSincePlanting && day <= daysSincePlanting + 7) {
                        recommendations.add(new Recommendation(
                                activity.activityName,
                                activity.description,
                                "UPCOMING",
                                day,
                                "In " + (day - daysSincePlanting) + " days"
                        ));
                        break;
                    }
                }
            }
        }

        // Add growth stage info
        int growthPercentage = (int) ((daysSincePlanting * 100) / crop.growthDays);
        String stage = getGrowthStage(growthPercentage);
        recommendations.add(0, new Recommendation(
                "Growth Stage",
                "Current stage: " + stage + " (" + growthPercentage + "% complete)",
                "INFO",
                (int) daysSincePlanting,
                "Current Status"
        ));

        return recommendations;
    }

    private String getGrowthStage(int percentage) {
        if (percentage < 10) return "Germination";
        else if (percentage < 30) return "Seedling";
        else if (percentage < 50) return "Vegetative Growth";
        else if (percentage < 70) return "Flowering/Reproductive";
        else if (percentage < 90) return "Maturation";
        else return "Ready for Harvest";
    }
}

// Recommendation Model
class Recommendation {
    String activity;
    String description;
    String priority;
    int dayNumber;
    String timing;

    public Recommendation(String activity, String description, String priority, int dayNumber, String timing) {
        this.activity = activity;
        this.description = description;
        this.priority = priority;
        this.dayNumber = dayNumber;
        this.timing = timing;
    }
}

// Main GUI
class FarmingGUI extends JFrame {
    private CropDatabase database;
    private RecommendationEngine engine;
    private List<PlantingRecord> plantingRecords;

    private JComboBox<String> cropSelector;
    private JTextField plantingDateField;
    private JTextField locationField;
    private JTextField areaField;
    private JTextArea recommendationArea;
    private DefaultTableModel tableModel;
    private JTable recordsTable;

    public FarmingGUI() {
        database = new CropDatabase();
        engine = new RecommendationEngine(database);
        plantingRecords = new ArrayList<>();

        setTitle("Smart Farming Recommendation System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(34, 139, 34));
        JLabel titleLabel = new JLabel("🌾 Smart Farming Recommendation System 🌾");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Main Content Panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Left Panel - Input Form
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Add New Crop Planting"));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Crop Selection
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Select Crop:"), gbc);

        cropSelector = new JComboBox<>(database.getAllCropNames().toArray(new String[0]));
        cropSelector.addActionListener(e -> displayCropInfo());
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(cropSelector, gbc);

        // Planting Date
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Planting Date (YYYY-MM-DD):"), gbc);

        plantingDateField = new JTextField(LocalDate.now().toString());
        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(plantingDateField, gbc);

        // Location
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Location:"), gbc);

        locationField = new JTextField("Farm Field 1");
        gbc.gridx = 1; gbc.gridy = 2;
        formPanel.add(locationField, gbc);

        // Area
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Area (acres):"), gbc);

        areaField = new JTextField("1.0");
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(areaField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Planting Record");
        addButton.setBackground(new Color(34, 139, 34));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> addPlantingRecord());

        JButton recommendButton = new JButton("Get Recommendations");
        recommendButton.setBackground(new Color(70, 130, 180));
        recommendButton.setForeground(Color.WHITE);
        recommendButton.addActionListener(e -> generateRecommendations());

        buttonPanel.add(addButton);
        buttonPanel.add(recommendButton);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        leftPanel.add(formPanel, BorderLayout.NORTH);

        // Crop Info Display
        JTextArea cropInfoArea = new JTextArea(10, 30);
        cropInfoArea.setEditable(false);
        cropInfoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane cropInfoScroll = new JScrollPane(cropInfoArea);
        cropInfoScroll.setBorder(BorderFactory.createTitledBorder("Crop Information"));
        leftPanel.add(cropInfoScroll, BorderLayout.CENTER);

        // Display initial crop info
        displayCropInfo();

        // Right Panel - Recommendations
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Recommendations & Records"));

        recommendationArea = new JTextArea();
        recommendationArea.setEditable(false);
        recommendationArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane recommendScroll = new JScrollPane(recommendationArea);
        recommendScroll.setBorder(BorderFactory.createTitledBorder("Current Recommendations"));

        // Records Table
        String[] columns = {"Crop", "Planted Date", "Days Since Planting", "Location", "Area"};
        tableModel = new DefaultTableModel(columns, 0);
        recordsTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(recordsTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Your Planting Records"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, recommendScroll, tableScroll);
        splitPane.setDividerLocation(300);
        rightPanel.add(splitPane, BorderLayout.CENTER);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        JLabel footerLabel = new JLabel("© 2025 Smart Farming System - Helping Farmers Grow Better");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        footerPanel.add(footerLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void displayCropInfo() {
        String selectedCrop = (String) cropSelector.getSelectedItem();
        if (selectedCrop == null) return;

        Crop crop = database.getCrop(selectedCrop);
        StringBuilder info = new StringBuilder();
        info.append("═══════════════════════════════════\n");
        info.append("Crop: ").append(crop.name).append("\n");
        info.append("═══════════════════════════════════\n\n");
        info.append("Total Growth Period: ").append(crop.growthDays).append(" days\n");
        info.append("Best Season: ").append(crop.season).append("\n");
        info.append("Soil Type: ").append(crop.soilType).append("\n\n");
        info.append("Activities Required:\n");
        info.append("─────────────────────────────────\n");

        for (ActivitySchedule activity : crop.activities.values()) {
            info.append("• ").append(activity.activityName).append("\n");
            info.append("  ").append(activity.description).append("\n");
            info.append("  Priority: ").append(activity.priority).append("\n\n");
        }

        ((JTextArea)((JScrollPane)((JPanel)cropSelector.getParent().getParent()).getComponent(1)).getViewport().getView()).setText(info.toString());
    }

    private void addPlantingRecord() {
        try {
            String crop = (String) cropSelector.getSelectedItem();
            LocalDate date = LocalDate.parse(plantingDateField.getText());
            String location = locationField.getText();
            double area = Double.parseDouble(areaField.getText());

            PlantingRecord record = new PlantingRecord(crop, date, location, area);
            plantingRecords.add(record);

            tableModel.addRow(new Object[]{
                    crop,
                    date.toString(),
                    record.getDaysSincePlanting() + " days",
                    location,
                    area + " acres"
            });

            JOptionPane.showMessageDialog(this, "Planting record added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            generateRecommendations();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateRecommendations() {
        if (plantingRecords.isEmpty()) {
            recommendationArea.setText("No planting records found.\nPlease add a crop planting record first.");
            return;
        }

        StringBuilder allRecommendations = new StringBuilder();
        allRecommendations.append("╔═══════════════════════════════════════════════════╗\n");
        allRecommendations.append("║       FARMING RECOMMENDATIONS REPORT              ║\n");
        allRecommendations.append("║       Date: ").append(LocalDate.now()).append("                        ║\n");
        allRecommendations.append("╚═══════════════════════════════════════════════════╝\n\n");

        for (PlantingRecord record : plantingRecords) {
            List<Recommendation> recommendations = engine.getRecommendations(record);

            allRecommendations.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            allRecommendations.append("CROP: ").append(record.cropName).append("\n");
            allRecommendations.append("Location: ").append(record.location).append("\n");
            allRecommendations.append("Planted: ").append(record.plantingDate).append("\n");
            allRecommendations.append("Days Since Planting: ").append(record.getDaysSincePlanting()).append("\n");
            allRecommendations.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            if (recommendations.isEmpty()) {
                allRecommendations.append("No specific activities scheduled for today.\n\n");
            } else {
                for (Recommendation rec : recommendations) {
                    String priorityIcon = getPriorityIcon(rec.priority);
                    allRecommendations.append(priorityIcon).append(" ").append(rec.activity).append("\n");
                    allRecommendations.append("   Timing: ").append(rec.timing).append("\n");
                    allRecommendations.append("   Details: ").append(rec.description).append("\n");
                    allRecommendations.append("   Priority: ").append(rec.priority).append("\n\n");
                }
            }
        }

        recommendationArea.setText(allRecommendations.toString());
        recommendationArea.setCaretPosition(0);
    }

    private String getPriorityIcon(String priority) {
        switch (priority) {
            case "CRITICAL": return "🔴";
            case "HIGH": return "🟠";
            case "MEDIUM": return "🟡";
            case "UPCOMING": return "🔵";
            default: return "ℹ️";
        }
    }
}