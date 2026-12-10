import styles from './page.module.scss';

interface pageProps {

}

export const page = ({ }: pageProps) => {
    return (
        <div className={styles.page}>
            Stock
        </div>
    );
};

export default page;