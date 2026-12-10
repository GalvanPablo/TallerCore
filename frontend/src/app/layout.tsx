import type { Metadata } from "next";
import { DM_Sans, Martian_Mono } from "next/font/google";
import "@/styles/globals.scss";

const fontSans = DM_Sans({
    variable: "--font-sans-google",
    subsets: ["latin"],
});

const fontMono = Martian_Mono({
    variable: "--font-mono-google",
    subsets: ["latin"],
});

export const metadata: Metadata = {
    title: "TallerCore | Producción y Corte",
    description: "Sistema de gestión de taller y optimización de corte para carpintería",
};

export default function RootLayout({ children }: LayoutProps<"/">) {
    return (
        <html
            lang="es"
            data-theme="dark"
            className={`${fontSans.variable} ${fontMono.variable}`}
        >
            <body>{children}</body>
        </html>
    );
}
