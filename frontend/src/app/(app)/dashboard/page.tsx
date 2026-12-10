import styles from './page.module.scss';

interface pageProps {

}

export const page = ({ }: pageProps) => {
    return (
        <div className={styles.page}>
            Dashboard
        </div>
    );
};

export default page;