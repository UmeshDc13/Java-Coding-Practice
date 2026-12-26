public class CmdArgs {
    public static void main(String[] args) {
		// or we can gave if statement to remember
		if(args.length <2) {
			System.out.println("Usage: java CmdArgs <name> <location>");
			return;
		}
		
		String name = args[0];
		String location = args[1];
		// command line arguments like user want to gave output by type name in cmd after compiling the code , will running cmd 
		// if you developing any application like reading file, user can pass file name as a command line arguments
		//if u dont pass cmdargs it will through ArrayIndexOutOfBoundsException
		
		
		
		
        System.out.println("Welcome to Kodewala Java Practice!" + name );
        System.out.println( name + "Welcome to Kodewala Java Practice!" + location);
		
    }
}