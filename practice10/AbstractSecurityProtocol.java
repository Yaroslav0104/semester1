package semester1.practice10;

abstract class AbstractSecurityProtocol {
    protected abstract boolean authenticateUser(String token);
    protected abstract String executePayload(String command);

    public final String runSecureCommand(String token, String command) {
        if (token == null || !authenticateUser(token)) {
            return "403 FORBIDDEN";
        }
        return "[AUDITED] " + executePayload(command);
    }
}

class JwtSecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) { return token.startsWith("Bearer_VALID"); }
    @Override
    protected String executePayload(String command) { return "JWT executed: " + command; }
}

class ApiKeySecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) { return token.startsWith("KEY_SECRET"); }
    @Override
    protected String executePayload(String command) { return "API Key executed: " + command; }
}

