package record;

public record ShootingResult(
        boolean success,
        String shooterName,
        String targetName,
        String ammunitionUsed
) {
    public static ShootingResult miss(String shooter, String target) {
        return new ShootingResult(
                false,      // не попал
                shooter,    // имя стрелка
                target,     // имя цели
                "none"      // патрон не использован
        );
    }
}