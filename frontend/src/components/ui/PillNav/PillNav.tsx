"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import { LucideIcon } from "lucide-react";
import styles from "./PillNav.module.scss";

export interface NavItem {
    label: string;
    href: string;
    icon: LucideIcon;
}

interface PillNavProps {
    items: NavItem[];
}

export function PillNav({ items }: PillNavProps) {
    const pathname = usePathname();

    return (
        <nav className={styles.container} aria-label="Navegación principal">
            {items.map((item) => {
                const isActive =
                    item.href === "/dashboard"
                        ? pathname === "/dashboard"
                        : pathname.startsWith(item.href);

                const Icon = item.icon;

                return (
                    <Link
                        key={item.href}
                        href={item.href}
                        className={`${styles.pill} ${isActive ? styles.active : ""}`}
                        aria-label={item.label}
                    >
                        <Icon size={17} strokeWidth={2.2} className={styles.icon} />
                        <span className={styles.label}>{item.label}</span>
                    </Link>

                );
            })}
        </nav>
    );
}
