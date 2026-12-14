package semester1.practice10;

interface Authenticatable {
    boolean verifySignature(String key);
}

interface Auditable {
    String getAuditTrail();
}

interface BlockchainSmartContract extends Authenticatable, Auditable {
    boolean executeContract(double gasLimit);
}

class EscrowSmartContract implements BlockchainSmartContract {
    private final String expectedKey;
    private final String log;

    public EscrowSmartContract(String expectedKey, String log) {
        this.expectedKey = expectedKey;
        this.log = log;
    }

    @Override
    public boolean verifySignature(String key) { return expectedKey.equals(key); }
    @Override
    public String getAuditTrail() { return log; }
    @Override
    public boolean executeContract(double gasLimit) { return gasLimit >= 21000; }
}
