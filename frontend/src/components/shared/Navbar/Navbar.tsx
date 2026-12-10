import Link from "next/link";
import { LayoutDashboard, FolderKanban, Layers, Package } from "lucide-react";
import { PillNav, NavItem } from "@/components/ui/PillNav/PillNav";
import { WorkspacePill } from "@/components/shared/WorkspacePill/WorkspacePill";
import styles from "./Navbar.module.scss";

const NAV_ITEMS: NavItem[] = [
    { label: "Dashboard", href: "/dashboard", icon: LayoutDashboard },
    { label: "Proyectos", href: "/proyectos", icon: FolderKanban },
    { label: "Materiales", href: "/materiales", icon: Layers },
    { label: "Stock", href: "/stock", icon: Package },
];

interface NavbarProps {
    tallerNombre: string;
    userName: string;
    userEmail: string;
    userPicture?: string;
    onLogout: () => void;
    showNavigation?: boolean;
    showQuickAction?: boolean;
}

export function Navbar({
    tallerNombre,
    userName,
    userEmail,
    userPicture,
    onLogout,
    showNavigation = true,
    showQuickAction = true,
}: NavbarProps) {
    return (
        <header className={styles.header}>
            <Link href="/dashboard" className={styles.brandPill}>
                <span className={styles.brandDot} />
                <span>TallerCore</span>
            </Link>

            {showNavigation && <PillNav items={NAV_ITEMS} />}

            <WorkspacePill
                tallerNombre={tallerNombre}
                userName={userName}
                userEmail={userEmail}
                userPicture={userPicture}
                onLogout={onLogout}
                showQuickAction={showQuickAction}
            />
        </header>
    );
}
