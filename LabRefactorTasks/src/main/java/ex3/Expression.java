package ex3;

public class Expression {
//Primitive obsession & switch statement:
//Multi-purpose class with unused fields:
	private final Operation operation;

	// Replace conditional with polymorphism
	public Expression(int constant) {
		this.operation = new ConstantOperation(constant);
	}

	//Replace conditional with polymorphism
	public Expression(char op, Expression left, Expression right) {
		this.operation = createOperation(op, left, right);
	}

	// Extract method
	private static Operation createOperation(char op, Expression left, Expression right) {
		switch (op) {
			case '+':
				return new AdditionOperation(left, right);
			case '-':
				return new SubtractionOperation(left, right);
			case '*':
				return new MultiplicationOperation(left, right);
			case '/':
				return new DivisionOperation(left, right);
			default:
				throw new IllegalStateException();
		}
	}

	//Polymorphic dispatch
	public int evaluate() {
		return operation.evaluate();
	}

	private interface Operation {
		int evaluate();
	}

	private static final class ConstantOperation implements Operation {
		private final int value;

		private ConstantOperation(int value) {
			this.value = value;
		}

		@Override
		public int evaluate() {
			return value;
		}
	}

	private static final class AdditionOperation implements Operation {
		private final Expression left;
		private final Expression right;

		private AdditionOperation(Expression left, Expression right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public int evaluate() {
			return left.evaluate() + right.evaluate();
		}
	}

	private static final class SubtractionOperation implements Operation {
		private final Expression left;
		private final Expression right;

		private SubtractionOperation(Expression left, Expression right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public int evaluate() {
			return left.evaluate() - right.evaluate();
		}
	}

	private static final class MultiplicationOperation implements Operation {
		private final Expression left;
		private final Expression right;

		private MultiplicationOperation(Expression left, Expression right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public int evaluate() {
			return left.evaluate() * right.evaluate();
		}
	}

	private static final class DivisionOperation implements Operation {
		private final Expression left;
		private final Expression right;

		private DivisionOperation(Expression left, Expression right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public int evaluate() {
			return left.evaluate() / right.evaluate();
		}
	}
}