import React from 'react';
import PageHeader from '../components/PageHeader';
import StatCard from '../components/StatCard';
import SectionCard from '../components/SectionCard';

const DashboardPage = () => {
  const patterns = [
    { name: 'Fabrika Metodu (Factory Method)', desc: 'Ürün tiplerine göre nesne oluşturma mantığını kapsüller.' },
    { name: 'Durum Deseni (State)', desc: 'Sipariş durum geçişlerini ve davranışlarını yönetir.' },
    { name: 'Strateji Deseni (Strategy)', desc: 'Farklı ödeme yöntemlerinin dinamik olarak seçilmesini sağlar.' },
    { name: 'Adaptör Deseni (Adapter)', desc: 'Farklı kargo firması servislerini ortak bir yapıya dönüştürür.' },
    { name: 'Dekoratör Deseni (Decorator)', desc: 'Kargo ücretine ek hizmet maliyetlerinin eklenmesini sağlar.' },
    { name: 'Gözlemci Deseni (Observer)', desc: 'Stok kritik seviyeye düştüğünde uyarı mekanizmalarını tetikler.' },
    { name: 'Cephe Deseni (Facade)', desc: 'Karmaşık alt sistem işlemlerini tek bir basit arayüzde birleştirir.' },
    { name: 'Tekil Nesne (Singleton)', desc: 'Uygulama genelinde paylaşılan konfigürasyon bileşenlerini yönetir.' },
  ];

  const systemStats = [
    { title: 'Backend', value: 'Spring Boot 3.3.5', color: '#6db33f' },
    { title: 'Veritabanı', value: 'PostgreSQL 16', color: '#336791' },
    { title: 'Frontend', value: 'React + Vite', color: '#61dafb' },
    { title: 'Testler', value: 'API + Birim Testleri', color: '#f59e0b' },
  ];

  return (
    <div>
      <PageHeader 
        title="Genel Bakış" 
        subtitle="Sistem özeti, teknoloji yığını ve uygulanan tasarım desenleri." 
      />

      <SectionCard title="Sistem Hakkında" className="animate-fade-in" style={{ marginBottom: '2rem' }}>
        <p style={{ margin: 0, color: 'var(--text-main)', fontSize: '1.05rem', lineHeight: '1.7' }}>
          Smart Supply Logistics, modern bir tedarik zinciri ve lojistik yönetim sistemidir. 
          Bu uygulama, esnek, sürdürülebilir ve ölçeklenebilir bir yazılım mimarisi sunar.
        </p>
      </SectionCard>

      <div style={{ marginBottom: '2.5rem' }} className="animate-fade-in">
        <h2 style={{ fontSize: '1.25rem', fontWeight: 800, marginBottom: '1.25rem', color: 'var(--primary-color)', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
          <span style={{ width: '8px', height: '24px', backgroundColor: 'var(--accent-color)', borderRadius: '4px' }}></span>
          Teknoloji Yığını
        </h2>
        <div className="grid">
          {systemStats.map((stat, index) => (
            <StatCard 
              key={index}
              title={stat.title}
              value={stat.value}
              color={stat.color}
            />
          ))}
        </div>
      </div>

      <SectionCard title="Uygulanan Tasarım Desenleri" className="animate-fade-in">
        <p style={{ color: 'var(--text-muted)', marginBottom: '2rem', fontSize: '0.95rem' }}>
          Sistem mimarisinde kodun modülerliğini ve okunabilirliğini artırmak amacıyla aşağıdaki desenler entegre edilmiştir:
        </p>
        <div className="grid">
          {patterns.map((p, index) => (
            <div key={index} className="card pattern-card" style={{ marginBottom: 0, padding: '1.5rem' }}>
              <h4 style={{ margin: '0 0 0.75rem 0', color: 'var(--primary-color)', fontSize: '1.1rem', fontWeight: 700 }}>{p.name}</h4>
              <p style={{ margin: 0, fontSize: '0.875rem', color: 'var(--text-muted)', lineHeight: '1.5' }}>{p.desc}</p>
            </div>
          ))}
        </div>
      </SectionCard>
    </div>
  );
};

export default DashboardPage;
