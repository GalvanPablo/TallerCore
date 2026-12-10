import { AppHeader } from "@/components/shared/AppHeader/AppHeader";
import styles from "./layout.module.scss";

export default function AppLayout({
    children,
}: Readonly<{
    children: React.ReactNode;
}>) {
    return (
        <div className={styles.shell}>
            <AppHeader />
            <main className={styles.content}>{children}</main>
        </div>
    );
}
