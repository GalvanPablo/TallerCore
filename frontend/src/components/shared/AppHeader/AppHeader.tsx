"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import { Navbar } from "@/components/shared/Navbar/Navbar";

const BACKEND_URL = process.env.NEXT_PUBLIC_BACKEND_URL || "http://localhost:8080";

interface UserInfo {
    id: string;
    email: string;
    name: string;
    picture: string;
    tallerId: string;
    tallerNombre: string;
}

// Lee una cookie del navegador por su nombre (se usa para obtener el XSRF-TOKEN de Spring Security)
function getCookie(name: string): string | null {
    const match = document.cookie.match(new RegExp("(^| )" + name + "=([^;]+)"));
    return match ? decodeURIComponent(match[2]) : null;
}

export function AppHeader() {
    const router = useRouter();
    const [user, setUser] = useState<UserInfo | null>(null);

    // 1. Al montar el componente, verifica la sesión activa contra Spring Boot
    useEffect(() => {
        fetch(`${BACKEND_URL}/api/auth/me`, {
            credentials: "include", // Obligatorio para que el navegador envíe la cookie JSESSIONID
        })
            .then((res) => {
                if (!res.ok) throw new Error("No autenticado");
                return res.json();
            })
            .then((data: UserInfo) => setUser(data))
            .catch(() => {
                // Si la sesión expiró o no existe (401), redirige al Login
                router.replace("/");
            });
    }, [router]);

    // 2. Cierra la sesión cumpliendo con la protección CSRF de Spring Security (OWASP)
    const handleLogout = async () => {
        const csrfToken = getCookie("XSRF-TOKEN");

        await fetch(`${BACKEND_URL}/api/auth/logout`, {
            method: "POST",
            credentials: "include",
            headers: csrfToken ? { "X-XSRF-TOKEN": csrfToken } : {},
        });

        router.replace("/");
    };

    // Mientras valida la sesión no renderiza la barra para evitar parpadeos sin datos
    if (!user) return null;

    // 3. Entrega los datos reales al componente puramente visual (Navbar)
    return (
        <Navbar
            tallerNombre={user.tallerNombre}
            userName={user.name}
            userEmail={user.email}
            userPicture={user.picture}
            onLogout={handleLogout}
        />
    );
}
