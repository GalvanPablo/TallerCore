import styles from "./page.module.scss";

const BACKEND_URL = process.env.NEXT_PUBLIC_BACKEND_URL || "http://localhost:8080";

export default function LoginPage() {
    return (
        <main className={styles.container}>
            <div className={styles.card}>
                <h1 className={styles.title}>TallerCore</h1>
                <p className={styles.subtitle}>
                    Gestión de producción, despiece y optimización de corte
                </p>

                <a
                    href={`${BACKEND_URL}/oauth2/authorization/google`}
                    className={styles.googleBtn}
                >
                    Continuar con Google
                </a>
            </div>
        </main>
    );
}
