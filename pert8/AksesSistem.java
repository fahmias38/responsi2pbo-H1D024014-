public interface AksesSistem {
    abstract void login(String pin);
    abstract void logout();
    default String getRoleAkses() {
        return "Staff Biasa";
    }
    
}