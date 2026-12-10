import styles from "./Avatar.module.scss";

interface AvatarProps {
    src?: string;
    alt: string;
    size?: number;
}

export function Avatar({ src, alt, size = 38 }: AvatarProps) {
    return (
        <span
            className={styles.avatar}
            style={{ width: size, height: size, fontSize: size * 0.42 }}
        >
            {src ? (
                // eslint-disable-next-line @next/next/no-img-element
                <img src={src} alt={alt} className={styles.img} />
            ) : (
                <span>{alt.charAt(0).toUpperCase()}</span>
            )}
        </span>
    );
}
