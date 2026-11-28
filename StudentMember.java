public class StudentMember extends LibraryMember {
    public StudentMember(String nameOfBorrower, int id) {
        super(nameOfBorrower, id);
    }

    public StudentMember(String nameOfBorrower) {
        this(nameOfBorrower, 0000);
    }

    @Override
    public final int getMaxBooks() {
        return 3;
    }

    @Override
    public final int getPermittedLoanPeriod() {
        return 7;
    }

    @Override
    public final int getGracePeriod() {
        return 1;
    }

    @Override
    public final int getDailyPenaltyRate() {
        return 3;
    }

    @Override
    public final int getMaxPenalty() {
        return 30;
    }
}
