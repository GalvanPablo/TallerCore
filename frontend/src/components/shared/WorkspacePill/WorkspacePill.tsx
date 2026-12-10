import Link from "next/link";
import { Plus } from "lucide-react";
import { UserMenu } from "@/components/shared/UserMenu/UserMenu";
import styles from "./WorkspacePill.module.scss";

interface WorkspacePillProps {
    tallerNombre: string;
    userName: string;
    userEmail: string;
    userPicture?: string;
    onLogout: () => void;
    showQuickAction?: boolean;
}

export function WorkspacePill({
    tallerNombre,
    userName,
    userEmail,
    userPicture,
    onLogout,
    showQuickAction = true,
}: WorkspacePillProps) {
    return (
        <div className={styles.pill}>
            {showQuickAction && (
                <Link
                    href="/proyectos"
                    className={styles.quickActionBtn}
                    title="Nuevo Proyecto"
                    aria-label="Nuevo Proyecto"
                >
                    <Plus size={18} strokeWidth={2.5} />
                </Link>
            )}

            <span className={styles.tallerName}>{tallerNombre}</span>

            <UserMenu
                userName={userName}
                userEmail={userEmail}
                userPicture={userPicture}
                onLogout={onLogout}
            />
        </div>
    );
}
