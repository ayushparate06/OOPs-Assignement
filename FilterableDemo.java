interface Filterable {
    void apply_filter(String filterType);
    void reset_filter();
}

class ImageProcessor implements Filterable {
    private String currentFilter;

    public ImageProcessor() {
        this.currentFilter = "None";
    }

    @Override
    public void apply_filter(String filterType) {
        currentFilter = filterType;
        System.out.println("Image filter applied: " + filterType);
    }

    @Override
    public void reset_filter() {
        currentFilter = "None";
        System.out.println("Image filter reset to default");
    }

    public void displayFilter() {
        System.out.println("Current filter: " + currentFilter);
    }
}

class DataAnalyzer implements Filterable {
    private String currentFilter;

    public DataAnalyzer() {
        this.currentFilter = "None";
    }

    @Override
    public void apply_filter(String filterType) {
        currentFilter = filterType;
        System.out.println("Data filter applied: " + filterType);
    }

    @Override
    public void reset_filter() {
        currentFilter = "None";
        System.out.println("Data filter reset to default");
    }

    public void displayFilter() {
        System.out.println("Current filter: " + currentFilter);
    }
}

public class FilterableDemo {
    public static void main(String[] args) {
        ImageProcessor imageProcessor = new ImageProcessor();
        DataAnalyzer dataAnalyzer = new DataAnalyzer();

        System.out.println("--- Image Processor ---");
        imageProcessor.apply_filter("Sepia");
        imageProcessor.displayFilter();
        imageProcessor.reset_filter();
        imageProcessor.displayFilter();

        System.out.println("\n--- Data Analyzer ---");
        dataAnalyzer.apply_filter("SortByDate");
        dataAnalyzer.displayFilter();
        dataAnalyzer.reset_filter();
        dataAnalyzer.displayFilter();
    }
}
