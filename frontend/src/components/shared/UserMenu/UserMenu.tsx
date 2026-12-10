"use client";

import { useState, useRef, useEffect } from "react";
import { Sun, Moon, LogOut } from "lucide-react";
import { Avatar } from "@/components/ui/Avatar/Avatar";
import styles from "./UserMenu.module.scss";

interface UserMenuProps {
    userName: string;
    userEmail: string;
    userPicture?: string;
    onLogout: () => void;
}

export function UserMenu({
    userName,
    userEmail,
    userPicture,
    onLogout,
}: UserMenuProps) {
    const [open, setOpen] = useState(false);
    const [theme, setTheme] = useState<"dark" | "light">("dark");
    const containerRef = useRef<HTMLDivElement>(null);

    useEffect(() => {
        const handleClickOutside = (e: MouseEvent) => {
            if (containerRef.current && !containerRef.current.contains(e.target as Node)) {
                setOpen(false);
            }
        };
        document.addEventListener("mousedown", handleClickOutside);
        return () => document.removeEventListener("mousedown", handleClickOutside);
    }, []);

    const toggleTheme = () => {
        const next = theme === "dark" ? "light" : "dark";
        setTheme(next);
        document.documentElement.setAttribute("data-theme", next);
    };

    return (
        <div className={styles.wrapper} ref={containerRef}>
            <button
                type="button"
                className={styles.trigger}
                onClick={() => setOpen((prev) => !prev)}
                aria-label="Abrir menú de usuario"
                aria-expanded={open}
            >
                <Avatar src={userPicture} alt={userName} size={42} />
            </button>

            {open && (
                <div className={styles.dropdown}>
                    <div className={styles.userHeader}>
                        <span className={styles.userName}>{userName}</span>
                        <span className={styles.userEmail}>{userEmail}</span>
                    </div>

                    <button type="button" className={styles.menuItem} onClick={toggleTheme}>
                        {theme === "dark" ? <Sun size={16} /> : <Moon size={16} />}
                        <span>Tema: {theme === "dark" ? "Oscuro" : "Claro"}</span>
                    </button>

                    <button
                        type="button"
                        className={`${styles.menuItem} ${styles.dangerItem}`}
                        onClick={onLogout}
                    >
                        <LogOut size={16} />
                        <span>Cerrar sesión</span>
                    </button>
                </div>
            )}
        </div>
    );
}
