package main;

import java.util.Scanner;

public class UserInput {
	private static UserInput instance;
	private Scanner io;
	private boolean closed;

	private UserInput(Scanner io) {
		this.io = io;
		closed = false;
	}

	private UserInput() {

	}

	public static void setInstance(Scanner io) {
		instance = new UserInput(io);
	}

	public static UserInput getInstance() {
		return instance;
	}

	public boolean close() {
		if (!closed) {
			io.close();
			closed = true;
		}
		return closed;
	}

	public int nextIntNoCon(String description) {
		if (!closed) {
			System.out.print(description);
			System.out.print(": ");
			int num = 0;
			while (!io.hasNextInt()) {
				System.out.println("Invalid Response please enter as decimal. ");
				System.out.print(description);
				System.out.print(": ");
				io.nextLine();
			}
			num = io.nextInt();
			return num;
		}
		throw new IllegalStateException("Please re-instate instance instance");
	}

	public int nextIntNoCon(String description, int min, int max) {
		if (max <= min) {
			throw new IllegalArgumentException("max must be greater than min");
		}
		if (!closed) {

			int num = 0;
			do {
				System.out.print(description);
				System.out.print(": ");
				while (!io.hasNextInt()) {
					System.out.println("Invalid Response please enter as Integer. ");
					System.out.print(description);
					System.out.print(": ");
					io.nextLine();
				}
				num = io.nextInt();
				io.nextLine();
				if (num < min || num >= max) {
					System.out.println("Please have it so " + min + "<=num<" + max);

				}
			} while (num < min || num >= max);
			return num;
		}
		throw new IllegalStateException("Please re-instate instance");
	}

	public int nextIntCon(String description, int min, int max) {
		if (max <= min) {
			throw new IllegalArgumentException("max must be greater than min");
		}
		if (!closed) {
			while (true) {
				int num = this.nextIntNoCon(description, min, max);
				if (this.nextBoolean("You entered \"" + num + "\" is this correct")) {
					return num;
				}
				System.out.println("Try again");
			}
		}
		throw new IllegalStateException("Please re-instate instance");
	}

	public int nextIntCon(String description) {
		if (!closed) {
			while (true) {
				int num = this.nextIntNoCon(description);
				if (this.nextBoolean("You entered \"" + num + "\" is this correct")) {
					return num;
				}
				System.out.println("Try again");
			}
		}
		throw new IllegalStateException("Please re-instate instance");
	}

	public double nextDoubleNoCon(String description) {
		if (!closed) {
			System.out.print(description);
			System.out.print(": ");
			double num = 0;
			while (!io.hasNextDouble()) {
				System.out.println("Invalid Response please enter as decimal. ");
				System.out.print(description);
				System.out.print(": ");
				io.nextLine();
			}
			num = io.nextDouble();
			return num;
		}
		throw new IllegalStateException("Please re-instate instance instance");
	}

	public double nextDoubleNoCon(String description, double min, double max) {
		if (max <= min) {
			throw new IllegalArgumentException("max must be greater than min");
		}
		if (!closed) {

			double num = 0;
			do {
				System.out.print(description);
				System.out.print(": ");
				while (!io.hasNextDouble()) {
					System.out.println("Invalid Response please enter as decimal. ");
					System.out.print(description);
					System.out.print(": ");
					io.nextLine();
				}
				num = io.nextDouble();
				io.nextLine();
				if (num < min || num >= max) {
					System.out.println("Please have it so " + min + "<=num<" + max);

				}
			} while (num < min || num >= max);
			return num;
		}
		throw new IllegalStateException("Please re-instate instance");
	}

	public double nextDoubleCon(String description, double min, double max) {
		if (max <= min) {
			throw new IllegalArgumentException("max must be greater than min");
		}
		if (!closed) {
			while (true) {
				double num = this.nextDoubleNoCon(description, min, max);
				if (this.nextBoolean("You entered \"" + num + "\" is this correct")) {
					return num;
				}
				System.out.println("Try again");
			}
		}
		throw new IllegalStateException("Please re-instate instance");
	}

	public double nextDoubleCon(String description) {

		if (!closed) {
			while (true) {
				double num = this.nextDoubleNoCon(description);
				if (this.nextBoolean("You entered \"" + num + "\" is this correct")) {
					return num;
				}
				System.out.println("Try again");
			}
		}
		throw new IllegalStateException("Please re-instate instance");
	}

	public boolean nextBoolean(String description) {
		if (!closed) {
			while (true) {
				System.out.print(description + ": ");
				String str = io.next();
				io.nextLine();
				switch (str.toLowerCase()) {
				case "y":
				case "yes":
				case "1":
				case "true":
				case "t":
					return true;
				case "n":
				case "no":
				case "2":
				case "false":
				case "f":
					return false;
				default:
					System.out.println(
							"Please enter response as:\n\tFor true: \n\t\t-y\n\t\t-yes\n\t\t-1\n\t\t-true\n\t\t-t\n\tFor false:\n\t\t-n\n\t\t-no\n\t\t-2\n\t\t-false\n\t\t-f");
				}
			}
		}
		throw new IllegalStateException("Please re-instate instance");

	}

	public String nextLineNoCon(String description) {
		if (!closed) {
			System.out.print(description + ": ");
			return io.nextLine();
		}
		throw new IllegalStateException("Please reinstate instance");
	}

	public String nextLineCon(String description) {
		if (!closed) {
			while (true) {
				System.out.print(description + ": ");
				String line = io.nextLine();
				if (this.nextBoolean("You entered \n\t\"" + line + "\"\nIs this correct")) {
					return line;
				}
				System.out.println("Try again");
			}
		}
		throw new IllegalStateException("Please reinstate instance");
	}
}
