import io.muzoo.ssc.assignment.tracker.SscAssignment;
import org.apache.commons.cli.*;


class Commands{
    static final Option count = new Option("c", "count", false, "count the number of duplicates");
    static final Option algorithm = new Option("a", "algorithm", true, "specify the algorithm to use");
    static final Option print = new Option("p", "print", false, "print relative paths of all duplicates grouped together");
    static final Option path = new Option("f", "path", true, "specify the path to the target directory");
}



public class Main  extends SscAssignment{
    public static void main(String[] args) {
        System.out.println("Hello World\n");
        Options options = new Options();
        options.addOption(Commands.count);
        options.addOption(Commands.algorithm);
        options.addOption(Commands.print);
        options.addOption(Commands.path);

        CommandLineParser parser = new DefaultParser();
        HelpFormatter formatter = new HelpFormatter();

        try {
            CommandLine command = parser.parse(options, args);

//            if (command.hasOption("c")) {
//                System.out.println("Counting duplicates");
//                // do something
//            }
//            if (command.hasOption("a")) {
//                System.out.println("Using algorithm: " + command.getOptionValue("a"));
//                // do something
//            }
//            if (command.hasOption("p")) {
//                System.out.println("Printing duplicates");
//                // do something
//            }
//            if (command.hasOption("f")) {
//                System.out.println("Path: " + command.getOptionValue("f"));
//                // do something
//            }
            String folderPath = command.getOptionValue("f");
            String algorithm = command.getOptionValue("a");
            boolean count = command.hasOption("c");
            boolean print = command.hasOption("p");

            // if cmd has option whatever do this
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
    }
}
