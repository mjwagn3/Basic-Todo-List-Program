package main;

import java.util.Scanner;

import myQueue.MyPrioirtyQueue;

public class Main {
	static MyPrioirtyQueue<String> todoList;
	static int choice;
	public static void main(String[]args) {
		UserInput.setInstance(new Scanner(System.in));
		todoList = new MyPrioirtyQueue<>(10,true);
		while (true) {
		    menu();
		    if (choice == 5) break;

		    switch (choice) {
		        case 1: addTo(); break;
		        case 2: viewTodo(); break;
		        case 3: completeTodo(); break;
		        case 4: limitTodo(); break;
		    }
		}

		System.out.println("Thank you for using program.");
		System.out.print("You completed ");
		System.out.print(todoList.completedTasks());
		System.out.println(" task(s). Nice job");
	}

	private static int menu() {
		
		
			choice= UserInput.getInstance().nextIntNoCon(menuDescription(), 1, 6);
			return choice;

	}
	private static void limitTodo() {
		boolean canAdd = !UserInput.getInstance().nextBoolean("Do you want to limit the amount of todos");
		todoList.setCanAdd(canAdd);
		if(!canAdd) {
			int dif = todoList.capacity()-todoList.size();
			System.out.print("Can add only ");
			System.out.print(dif);
			System.out.println(" more task(s).");
			System.out.println("To add more tasks please complete current tasks");
		}else {
			System.out.println("Can add unlimited tasks");
		}
	}
	private static void completeTodo() {
		String todo = todoList.pop();
		if(todo==null) {
			System.out.println("No todo were completed");
		}else {
			System.out.print("\"");
			System.out.print(todo);
			System.out.println("\" is completed");
		}
	}
	private static void viewTodo() {
		System.out.println();
		System.out.println("Tasks");
		System.out.println(todoList.toString());
		System.out.println();
	}
	private static void addTo() {
		String task=UserInput.getInstance().nextLineCon("Enter task");
		int importance = UserInput.getInstance().nextIntCon("What level of importance is \n\t\""+task+"\" \n Please note 1 as very important to 10 as least important",1,11);
		if(todoList.offer(task, importance)) {
			System.out.println("Task added Successfully");
		}else {
			System.out.println("Too many tasks, please complete");
		}
	}
	private static String menuDescription() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("1) Add todo\n");
		sb.append("2) View todo\n");
		sb.append("3) Complete todo\n");
		sb.append("4) limit todo\n");
		sb.append("5) End Program\n");
		sb.append("Please select choice");
		return sb.toString();
		
	}
}
